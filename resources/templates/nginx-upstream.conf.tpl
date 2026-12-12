upstream ${APP_NAME}_${ENVIRONMENT} {
    server 127.0.0.1:${PORT};
    # Active release path: /opt/sim-deploy/${ENVIRONMENT}/${APP_NAME}/current
}
