#!/usr/bin/env bash

seq 1 10 | xargs -I {} -P 10 curl -X 'POST' \
  'http://localhost:8080/auftrag/999' \
  -H 'accept: application/json' \
  -d ''

