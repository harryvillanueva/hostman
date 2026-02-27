document.addEventListener('DOMContentLoaded', () => {

    const btnAddHeader = document.getElementById('btn-add-header');
    const headersContainer = document.getElementById('headers-container');
    const btnSend = document.getElementById('btn-send');


    if (btnAddHeader) {
        btnAddHeader.addEventListener('click', () => {
            const row = document.createElement('div');
            row.className = 'header-row';
            row.innerHTML = `
                <input type="text" class="header-key" placeholder="Key (ej: Authorization)">
                <input type="text" class="header-value" placeholder="Value (ej: Bearer token)">
                <button type="button" class="btn-remove">X</button>
            `;


            row.querySelector('.btn-remove').onclick = () => row.remove();

            headersContainer.appendChild(row);
        });
    }


    if (btnSend) {
        btnSend.addEventListener('click', async () => {
            const url = document.getElementById('url').value;
            const method = document.getElementById('method').value;
            const body = document.getElementById('request-body').value;
            const output = document.getElementById('response-output');
            const statusBadge = document.getElementById('status-badge');

            if (!url) return alert("Por favor, ingresa una URL");


            const headers = {};
            document.querySelectorAll('.header-row').forEach(row => {
                const key = row.querySelector('.header-key').value.trim();
                const value = row.querySelector('.header-value').value.trim();
                if (key) headers[key] = value;
            });

            output.textContent = "HOSTMAN enviando petición...";

            try {
                const response = await fetch('/api/requests/send', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ url, method, body, headers })
                });

                const data = await response.json();
                statusBadge.textContent = `Status: ${response.status}`;
                output.textContent = JSON.stringify(data, null, 2);

                loadHistory();

            } catch (error) {
                output.textContent = "Error de comunicación con el servidor.";
                console.error(error);
            }
        });
    }


    loadHistory();
});


async function loadHistory() {
    const historyList = document.getElementById('history-list');
    if (!historyList) return;

    try {
        const response = await fetch('/api/requests/history');
        const history = await response.json();

        historyList.innerHTML = '';
        history.reverse().forEach(req => {
            const li = document.createElement('li');
            li.className = 'history-item';
            li.innerHTML = `
                <div class="history-content">
                    <span class="method-badge ${req.method.toLowerCase()}">${req.method}</span>
                    <span class="url-text" title="${req.url}">${req.url}</span>
                </div>
                <button class="btn-delete-item" data-id="${req.id}">🗑️</button>
            `;


            li.querySelector('.history-content').onclick = () => {
                document.getElementById('url').value = req.url;
                document.getElementById('method').value = req.method;
                document.getElementById('request-body').value = req.body || '';
            };


            li.querySelector('.btn-delete-item').onclick = async (e) => {
                e.stopPropagation();
                if (confirm("¿Seguro que quieres borrar esta petición?")) {
                    await fetch(`/api/requests/history/${req.id}`, { method: 'DELETE' });
                    loadHistory();
                }
            };

            historyList.appendChild(li);
        });
    } catch (e) { console.error("Error historial:", e); }
}