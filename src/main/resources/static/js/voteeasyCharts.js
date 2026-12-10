/* global Chart */
function drawVoteEasyPieChart(id, title, rows) {
    return new Chart(document.getElementById(id), {
        type: 'pie',
        data: {
            labels: rows.map(function (row) { return row[0]; }),
            datasets: [{ data: rows.map(function (row) { return row[1]; }) }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                title: { display: true, text: title },
                legend: { position: 'bottom' },
                tooltip: {
                    callbacks: {
                        label: function (context) {
                            var total = context.dataset.data.reduce(function (sum, value) { return sum + Number(value); }, 0);
                            var percentage = total > 0 ? (Number(context.raw) / total * 100).toFixed(1) : '0.0';
                            return context.label + ': ' + context.raw + ' (' + percentage + '%)';
                        }
                    }
                }
            }
        }
    });
}
