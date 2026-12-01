const map = L.map('map').setView(
    [61.4978, 23.7610], 12
);

L.tileLayer(
    'https://tile.openstreetmap.org/{z}/{x}/{y}.png',
    {
        attribution: '© OpenStreetMap contributors'
    }
).addTo(map);

// L.marker([61.4978, 23.7610], { pmIgnore: true }).addTo(map);