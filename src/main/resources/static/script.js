const display = document.getElementById('display');
const historyList = document.getElementById('historyList');

function appendToDisplay(value) {
    display.value += value;
}

function clearDisplay() {
    display.value = '';
}

function deleteLast() {
    display.value = display.value.slice(0, -1);
}

async function calculateResult() {
    const expression = display.value;
    if (!expression) return;

    try {
        // CALLING YOUR JAVA BACKEND
        const response = await fetch('http://localhost:8080/api/calculate', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ expression: expression })
        });

        const data = await response.json();
        display.value = data.result;
        
        // Refresh the history after calculation
        fetchHistory();
    } catch (error) {
        display.value = "Error";
        console.error("Backend unreachable:", error);
    }
}

async function fetchHistory() {
    try {
        const response = await fetch('http://localhost:8080/api/history');
        const history = await response.json();
        
        historyList.innerHTML = '';
        history.reverse().forEach(item => {
            const li = document.createElement('li');
            li.className = 'history-item';
            li.innerHTML = `<span>${item.expression}</span> = <strong>${item.result}</strong>`;
            historyList.appendChild(li);
        });
    } catch (e) {
        console.log("Could not load history");
    }
}

// Load history when page opens
fetchHistory();