import threading
import asyncio
import app

_started = False
_lock = threading.Lock()

def start_server():
    global _started
    with _lock:
        if _started:
            return
        _started = True
    def runner():
        asyncio.run(app.main())
    threading.Thread(target=runner, daemon=True, name='GivDGloryBackend').start()
