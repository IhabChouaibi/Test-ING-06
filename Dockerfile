FROM ubuntu:latest
LABEL authors="iheb"

ENTRYPOINT ["top", "-b"]