@echo off
curl.exe -N -H "Accept: text/event-stream" http://localhost:8080/api/reservations/stream
pause
