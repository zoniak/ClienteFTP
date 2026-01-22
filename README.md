# Ejemplo de conexion FTP en Java a servidor Ubuntu en Oracle Cloud.

Para habilitar el servidor Oracle:
1. Debe de tener una ip publica alcanzable.
2. Su red virtual debe tener habilitadas como reglas de entrada, los puertos 21 y del 30000 al 30050 en TCP desde todo internet
3. Instalar vsftpd en servidor Linux
4. Habilitar iptables
---
Para habilitar iptables:

//Las insertamos en la posición 1 (la máxima prioridad)

sudo iptables -I INPUT 1 -p tcp --dport 21 -j ACCEPT

sudo iptables -I INPUT 1 -p tcp --dport 30000:30050 -j ACCEPT

---
//Guardamos

sudo netfilter-persistent save

---
Para comprobar desde windows:

curl telnet://80.225.190.216:21

Credits: @Zoniak & @alaslibress
