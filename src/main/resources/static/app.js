const API = "http://localhost:8080/api/products";

function addProduct() {

    const product = {
        name: document.getElementById("name").value,
        price: document.getElementById("price").value,
        stock: document.getElementById("stock").value
    };

    fetch(API, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(product)
    })
        .then(res => res.json())
        .then(() => {
            alert("Product Added");
            loadProducts();
        });
}

function loadProducts() {
    fetch(API)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("list");
            list.innerHTML = "";

            data.forEach(p => {
                const li = document.createElement("li");
                li.innerText = p.name + " - ₹" + p.price;
                list.appendChild(li);
            });
        });
}

loadProducts();