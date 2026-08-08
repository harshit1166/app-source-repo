import logging
from flask import Flask, jsonify

logging.basicConfig(
    level=logging.INFO,
    format='{"time":"%(asctime)s","level":"%(levelname)s","service":"python-backend","msg":"%(message)s"}'
)
log = logging.getLogger(__name__)
app = Flask(__name__)

@app.route("/health")
def health():
    log.info("health check OK")
    return jsonify(status="UP")

@app.route("/")
def root():
    log.info("root endpoint hit")
    return jsonify(message="Hello from Python backend", service="python-backend")

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
