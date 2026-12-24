const messagesEl = document.getElementById('messages');
const welcomeEl = document.getElementById('welcome');
const inputEl = document.getElementById('messageInput');
const sendBtn = document.getElementById('sendBtn');
const newChatBtn = document.getElementById('newChatBtn');
const chatArea = document.getElementById('chatArea');

let loading = false;

// 输入框自动增高
inputEl.addEventListener('input', () => {
    inputEl.style.height = 'auto';
    inputEl.style.height = Math.min(inputEl.scrollHeight, 160) + 'px';
});

// Enter 发送，Shift+Enter 换行
inputEl.addEventListener('keydown', (e) => {
    if (e.key === 'Enter' && !e.shiftKey) {
        e.preventDefault();
        sendMessage();
    }
});

sendBtn.addEventListener('click', sendMessage);

newChatBtn.addEventListener('click', () => {
    messagesEl.innerHTML = '';
    welcomeEl.style.display = 'flex';
});

function scrollToBottom() {
    chatArea.scrollTop = chatArea.scrollHeight;
}

// 追加一条消息，返回气泡元素以便后续填充
function appendMessage(role, text) {
    welcomeEl.style.display = 'none';

    const row = document.createElement('div');
    row.className = 'msg-row ' + role;

    const avatar = document.createElement('div');
    avatar.className = 'msg-avatar';
    avatar.textContent = role === 'user' ? 'U' : '🐳';

    const bubble = document.createElement('div');
    bubble.className = 'bubble';
    bubble.textContent = text;

    row.appendChild(avatar);
    row.appendChild(bubble);
    messagesEl.appendChild(row);
    scrollToBottom();
    return bubble;
}

// 显示"思考中"占位气泡
function appendTyping() {
    const bubble = appendMessage('ai', '');
    bubble.innerHTML = '<span class="typing"><span></span><span></span><span></span></span>';
    return bubble;
}

function setLoading(state) {
    loading = state;
    sendBtn.disabled = state;
}

// 解析单个 SSE 事件块，提取 data: 后的内容（多行 data 按 \n 连接）
// 注意：Spring 的 SSE 输出为 "data:<内容>"，冒号后不带空格，故不额外裁剪前导空格
function parseSseEvent(rawEvent) {
    const dataLines = [];
    for (const line of rawEvent.split('\n')) {
        if (line.startsWith('data:')) {
            dataLines.push(line.slice(5));
        }
    }
    return dataLines.join('\n');
}

async function sendMessage() {
    const message = inputEl.value.trim();
    if (!message || loading) {
        return;
    }

    appendMessage('user', message);
    inputEl.value = '';
    inputEl.style.height = 'auto';

    const typingBubble = appendTyping();
    setLoading(true);

    try {
        // /chat/stream 以 SSE(text/event-stream) 流式推送，逐块读取实时渲染
        const resp = await fetch('/chat/stream', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
                'Accept': 'text/event-stream'
            },
            body: new URLSearchParams({ message })
        });

        if (!resp.ok) {
            throw new Error('请求失败，状态码：' + resp.status);
        }

        const reader = resp.body.getReader();
        const decoder = new TextDecoder('utf-8');
        let buffer = '';
        let answer = '';
        let started = false;

        while (true) {
            const { done, value } = await reader.read();
            if (done) break;

            buffer += decoder.decode(value, { stream: true }).replace(/\r/g, '');

            // SSE 事件以空行(\n\n)分隔，逐个取出已完整的事件
            let idx;
            while ((idx = buffer.indexOf('\n\n')) !== -1) {
                const rawEvent = buffer.slice(0, idx);
                buffer = buffer.slice(idx + 2);

                const text = parseSseEvent(rawEvent);
                if (!text) continue;

                if (!started) {
                    typingBubble.textContent = '';   // 收到首块，清除"思考中"动画
                    started = true;
                }
                answer += text;
                typingBubble.textContent = answer;   // 实时追加，形成打字机效果
                scrollToBottom();
            }
        }

        if (!started) {
            typingBubble.textContent = '（AI 返回了空内容）';
        }
    } catch (err) {
        typingBubble.classList.add('error');
        typingBubble.textContent = '出错了：' + err.message;
    } finally {
        setLoading(false);
        scrollToBottom();
        inputEl.focus();
    }
}

inputEl.focus();
