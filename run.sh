#!/bin/bash

mvn -DskipTests clean package
docker build -t smb_bjb/queryservice .
docker container rm query
docker run --name=query -p 9031:9031 smb_bjb/queryservice:latest

