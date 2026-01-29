function transformWeather(csvLine) {
    if (!csvLine.trim()) return ""; // return empty string, not array

    var values = csvLine.split(',');

    var latitude = parseFloat(values[0]);
    var longitude = parseFloat(values[1]);
    var timezone = values[2];
    var elevation = parseFloat(values[3]);
    var timestamp = values[4];
    var temperature_c = parseFloat(values[5]);

    var ingestion_date = new Date().toISOString().split('T')[0];

    var obj = {
        latitude: latitude,
        longitude: longitude,
        timezone: timezone,
        elevation: elevation,
        timestamp: timestamp,
        temperature_c: temperature_c,
        ingestion_date: ingestion_date
    };

    // ✅ Return a JSON string directly
    return JSON.stringify(obj);
}
