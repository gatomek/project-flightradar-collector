#!/bin/bash

CERT_ORIGIN=/etc/letsencrypt/live/{{ server_dns }}/fullchain.pem
CERT_TARGET=/home/{{ app_name }}/app/fullchain.pem

KEY_ORIGIN=/etc/letsencrypt/live/{{ server_dns }}/privkey.pem
KEY_TARGET=/home/{{ app_name }}/app/privkey.pem

function areFilesSame() {
  local origin=$(sha256sum "$1" | cut -d ' ' -f 1)
  local target=$(sha256sum "$2" | cut -d ' ' -f 1)

  if [[ "$origin" == "$target" ]]; then
    return 1
  else
    return 0
  fi
}

function updateFile() {
  echo "Updating file $2"
  cp $1 $2
  chown {{ app_name }}:{{ app_name }} $2
  chmod 600 $2
}

function updateKeystore() {
  echo "Updating keystore"
  openssl pkcs12 -export -out /home/{{ app_name }}/app/keystore.p12 -inkey $1 -in $2 -name {{ app_name }} -passout pass:'{{ keystore_password }}'
  chown {{ app_name }}:{{ app_name }} /home/{{ app_name }}/app/keystore.p12
  chmod 600 /home/{{ app_name }}/app/keystore.p12
}

function restartService() {
  echo "Restarting {{ app_name }}"
  systemctl restart {{ app_name }}
}

areFilesSame $CERT_ORIGIN $CERT_TARGET
CERT_SAME=$?
echo $CERT_SAME

areFilesSame $KEY_ORIGIN $KEY_TARGET
KEY_SAME=$?
echo $KEY_SAME

if [[ $CERT_SAME -eq 0 ]]; then
  updateFile $CERT_ORIGIN $CERT_TARGET
fi

if [[ $KEY_SAME -eq 0 ]]; then
  updateFile $KEY_ORIGIN $KEY_TARGET
fi

if [[ $CERT_SAME -eq 0 || $KEY_SAME -eq 0 ]]; then
  updateKeystore $KEY_TARGET $CERT_TARGET
  restartService
fi

echo "Done"
