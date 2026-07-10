#!/usr/bin/env bash
set -e
curl -N -H "Accept: text/event-stream" http://localhost:8080/api/reservations/stream
