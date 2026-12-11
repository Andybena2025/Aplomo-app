do shell script "if ! curl -s -m 2 -o /dev/null http://localhost:8080/; then nohup \"$HOME/Desktop/Abrir ALINEO.command\" </dev/null > \"$HOME/alineo_app.log\" 2>&1 & fi; for i in $(seq 1 120); do curl -s -m 2 -o /dev/null http://localhost:8080/ && break; sleep 1; done"
open location "http://localhost:8080"
set direccion to do shell script "ipconfig getifaddr en0 || ipconfig getifaddr en1 || true"
if direccion is not "" then
	activate
	display dialog "ALINEO está abierta." & return & return & "Link para tus compañeros (mismo Wi-Fi):" & return & "http://" & direccion & ":8080" default answer ("http://" & direccion & ":8080") buttons {"OK"} default button "OK" with title "ALINEO" giving up after 60
end if
