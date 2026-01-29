function transform(line) {
    var values = line.split(',');

    // Ignore header row
    if (values[0].toLowerCase() === 'date') {
        return null;
    }

    // Map CSV columns to BigQuery schema field names
    var obj = {};
    obj.date = values[0];                  // DATE (YYYY-MM-DD)
    obj.symbol = values[1];                // STRING
    obj.open = parseInt(values[2]);      // INTEGER
    obj.high = parseInt(values[3]);      // INTEGER
    obj.low = parseInt(values[4]);       // INTEGER
    obj.close = parseInt(values[5]);     // INTEGER
    obj.volume_usd = parseInt(values[6], 10); // INTEGER

    return JSON.stringify(obj);
}
