/**
 * 
 */

let taskName = document.getElementById("taskName");
let des = document.getElementById("description");
let addbut = document.getElementById("add");
let delbut;
window.addEventListener("DOMContentLoaded", () => {
    viewAll();
})

addbut.addEventListener("click", () => {
    var xhr = new XMLHttpRequest();
    xhr.onreadystatechange = function() {
        if (this.readyState == 4 && this.status == 200) {
            console.log("Server is running");
        }
    }
    let data = {
        task: taskName.value,
        method: "addTask",
        description: des.value
    }

    xhr.open("POST", "http://localhost:8081/MVCPatternWork/TaskServlet");
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.send(JSON.stringify(data));
	
    window.location.reload();



})

function viewAll() {
    document.getElementById("taskdiv").innerText = "";
    console.log("coming");
    let options = {
        method: "GET",
        "Content-type": "application/json"
    }
    fetch("http://localhost:8081/MVCPatternWork/TaskServlet", options)
        .then((res) => {
            return res.json();
        }).then((data) => {
            console.log(data);
            for (let i = data.length - 1;i >= 0;i--) {
                let htag = document.createElement("h3");
                htag.innerText = "Task :\t" + data[i].task;

                let ptag = document.createElement("p");

                ptag.innerText = data[i].description;

                let div = document.createElement("div");
                div.append(htag);
                div.append(ptag);
                div.className = "taskMiniDiv";

                document.getElementById("taskdiv").append(div);
            }
        }).catch((err) => {
            console.log("error in getting json");
            console.log(err);
        })

}