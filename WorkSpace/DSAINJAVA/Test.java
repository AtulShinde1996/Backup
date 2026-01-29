   "parameters": {
        "inputFilePattern": "gs://my-airflow-weather-bucket/wather.csv",
        "JSONPath": "gs://my-airflow-weather-bucket/BigQuerySchema/bigquery.json",
        "outputTable": "rate-limiter-api-484305:weather.weather_hourly",
        "bigQueryLoadingTemporaryDirectory": "gs://my-airflow-weather-bucket",
        "javascriptTextTransformGcsPath": "gs://my-airflow-weather-bucket/udf/udf.js",
        "javascriptTextTransformFunctionName": "transformWeather"
    }


google-api-python-client
cloudevents
google-auth
google-auth-httplib2
google-auth-oauthlib




https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&hourly=temperature_2m