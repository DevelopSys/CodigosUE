const inputNombre = document.querySelector("#inputNombre");
const inputApellido = document.querySelector("#inputApellido");
const inputEdad = document.querySelector("#inputEdad");
const inputMail = document.querySelector("#inputMail");
const btnAdd = document.querySelector("#btnAdd");
const btnMostrar = document.querySelector("#btnMostrar");
const btnLimpiar = document.querySelector("#btnLimpiar");
const btnGuardar = document.querySelector("#btnGuardar");
const btnRecuperar = document.querySelector("#btnRecuperar");
const ulConctatos = document.querySelector("#listaContactos");

let lista = [];

btnAdd.addEventListener("click", (event) => {
  let nombre = inputNombre.value;
  let apellido = inputApellido.value;
  let edad = inputEdad.value;
  let mail = inputMail.value;
  // comprobaciones
  lista.push(new contact(nombre, apellido, mail, edad));
  clearInputs(inputNombre, inputEdad, inputMail, inputApellido);
  console.log(lista);
});
btnMostrar.addEventListener("click", (event) => {
  ulConctatos.innerHTML = "";
  lista.forEach((item) => {
    ulConctatos.innerHTML += `<li class="list-group-item">${item.toLI()}</li>`;
  });
});

btnLimpiar.addEventListener("click", (event) => {
  let contacto = lista.pop();
  if (contacto != undefined) {
    Swal.fire(`Usuario borrado correctamente: ${contacto.toLI()}}`);
  }
});

btnGuardar.addEventListener("click", () => {
  /* let contacto = new contact("Nombre", "Apellido", "mail", 123);
  localStorage.setItem("dato", 10);
  localStorage.setItem("objeto", JSON.stringify(contacto)); */
  if (lista.length > 0) {
    localStorage.setItem("lista", JSON.stringify(lista));
  }
});
btnRecuperar.addEventListener("click", () => {
  /* console.log("Dato recuperado " + localStorage.getItem("dato"));
  let contacto = localStorage.getItem("objeto");
  contacto = JSON.parse(contacto); */
  // console.log("Dato recuperado " + JSON.stringify(contacto));
  lista = JSON.parse(localStorage.getItem("lista"));
  
});

function clearInputs() {
  /* arguments.forEach((element) => {
    element.value = "";
  }); */
  for (let index = 0; index < arguments.length; index++) {
    const element = arguments[index];
    element.value = "";
  }
}
