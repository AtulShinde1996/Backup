import apache_beam as beam
from apache_beam.options.pipeline_options import PipelineOptions, GoogleCloudOptions
import argparse
import csv
from apache_beam.io.gcp.bigquery import WriteToBigQuery, BigQueryDisposition

# Function to parse CSV line into dict
def parse_csv(line):
    # Use csv.reader to handle commas properly
    for row in csv.reader([line]):
        return {
            'year': int(row[0]),
            'industry_code_ANZSIC': row[1],
            'industry_name_ANZSIC': row[2],
            'rme_size_grp': row[3],
            'variable': row[4],
            'value': float(row[5]) if row[5] else None,
            'unit': row[6]
        }

def run():
    parser = argparse.ArgumentParser()
    parser.add_argument('--input', required=True, help='GCS path to input CSV')
    parser.add_argument('--output', required=True, help='BigQuery table output, e.g. project:dataset.table')
    parser.add_argument('--runner', default='DirectRunner')
    parser.add_argument('--project', required=False)
    parser.add_argument('--region', required=False)
    parser.add_argument('--temp_location', required=False)
    parser.add_argument('--staging_location', required=False)
    args, beam_args = parser.parse_known_args()

    options = PipelineOptions(
        beam_args,
        runner=args.runner,
        project=args.project,
        region=args.region,
        temp_location=args.temp_location,
        staging_location=args.staging_location
    )

    with beam.Pipeline(options=options) as p:
        (p
         | "Read CSV from GCS" >> beam.io.ReadFromText(args.input, skip_header_lines=1)
         | "Parse CSV" >> beam.Map(parse_csv)
         | "Write to BigQuery" >> WriteToBigQuery(
                args.output,
                schema='year:INTEGER,industry_code_ANZSIC:STRING,industry_name_ANZSIC:STRING,rme_size_grp:STRING,variable:STRING,value:FLOAT,unit:STRING',
                write_disposition=BigQueryDisposition.WRITE_APPEND,
                create_disposition=BigQueryDisposition.CREATE_IF_NEEDED
            )
        )

if __name__ == '__main__':
    run()
