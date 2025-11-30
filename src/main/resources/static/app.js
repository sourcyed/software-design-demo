document.getElementById('notificationForm').addEventListener('submit', async function (e) {
  e.preventDefault();

  const submitBtn = document.getElementById('submitBtn');
  const type = document.getElementById('type').value;
  const recipient = document.getElementById('recipient').value;
  const message = document.getElementById('message').value;

  // UI Loading State
  submitBtn.classList.add('loading');
  submitBtn.disabled = true;

  try {
    const response = await fetch('/api/notifications', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({ type, recipient, message })
    });

    if (response.ok) {
      addLog(`Request submitted: ${type} to ${recipient}`);
      // Reset form
      document.getElementById('notificationForm').reset();
    } else {
      addLog('Error submitting request', true);
    }
  } catch (error) {
    console.error('Error:', error);
    addLog('Network error occurred', true);
  } finally {
    submitBtn.classList.remove('loading');
    submitBtn.disabled = false;
  }
});

function addLog(text, isError = false) {
  const list = document.getElementById('logList');
  const item = document.createElement('li');
  item.className = 'log-item' + (isError ? ' error' : ' success');

  const time = new Date().toLocaleTimeString();
  item.innerHTML = `<span>${time}</span> <strong>${text}</strong>`;

  list.insertBefore(item, list.firstChild);
}

// Connect to SSE Stream
const eventSource = new EventSource('/api/notifications/stream');

eventSource.onmessage = function (event) {
  addLog(event.data);
};

eventSource.onerror = function () {
  console.log("SSE connection lost, retrying...");
  eventSource.close();
  // Simple retry logic could be added here, but EventSource auto-retries by default usually.
};
