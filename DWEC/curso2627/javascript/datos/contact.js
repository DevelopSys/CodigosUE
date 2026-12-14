class contact {
  nombre;
  apellido;
  mail;
  edad;

  constructor(nombre, apellido, mail, edad) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.mail = mail;
    this.edad = edad;
  }

  toLI() {
    return `${this.nombre} ${this.apellido}`;
  }
}
