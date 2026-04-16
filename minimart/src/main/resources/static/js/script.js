// API_BASE = 'http://localhost:9080/minimart-0.0.1-SNAPSHOT' || 'http://localhost:9080/ROOT';

const API_BASE = window.location.origin + "/minimart-0.0.1-SNAPSHOT";

function showAlert(message, type = "success") {
    const alertBox = document.getElementById("alertBox");
    if (alertBox) {
        alertBox.innerHTML = `
            <div class="alert alert-${type} alert-dismissible fade show" role="alert">
                ${message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        `;
        // Auto-hide success alerts
        if (type === 'success') {
            setTimeout(() => {
                const alert = alertBox.querySelector('.alert');
                if (alert) alert.remove();
            }, 4000);
        }
    }
}

// Add Product
function addProduct() {
    const pname = document.getElementById("pname");
    const pcategory = document.getElementById("pcategory");
    const pprice = document.getElementById("pprice");
    const pqty = document.getElementById("pqty");
    
    if (!pname || !pcategory || !pprice || !pqty) {
        showAlert("Form elements not found", "danger");
        return;
    }

    const data = {
        name: pname.value.trim(),
        category: pcategory.value.trim(),
        price: Number(pprice.value),
        quantity: Number(pqty.value)
    };

    if (!data.name || !data.category || isNaN(data.price) || isNaN(data.quantity)) {
        showAlert("Please fill all fields correctly", "danger");
        return;
    }

    fetch(`${API_BASE}/product`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(data)
    })
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}: ${res.statusText}`);
        return res.text();
    })
    .then(msg => {
        let type = "success";

        if (
            msg.toLowerCase().includes("invalid") ||
            msg.toLowerCase().includes("not found") ||
            msg.toLowerCase().includes("already") ||
            msg.toLowerCase().includes("not enough")
        ) {
            type = "danger";
        }
        showAlert(msg || ":white_check_mark: Product added successfully!", type);
        clearForm('pname', 'pcategory', 'pprice', 'pqty');
    })
    .catch(err => showAlert("Error adding product: " + data.name, "danger"));
    
}

// Add Customer
function addCustomer() {
    const cname = document.getElementById("cname");
    const cphone = document.getElementById("cphone");
    
    if (!cname || !cphone) {
        showAlert("Form elements not found", "danger");
        return;
    }

    const data = {
        name: cname.value.trim(),
        phoneNo: cphone.value.replace(/\D/g, '') // Clean phone number
    };

    if (!data.name || data.phoneNo.length !== 10) {
        showAlert("Please enter valid name and 10-digit phone", "danger");
        return;
    }

    fetch(`${API_BASE}/customer`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(data)
    })
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}: ${res.statusText}`);
        return res.text();
    })
    .then(msg => {
        let type = "success";

        if (
            msg.toLowerCase().includes("invalid") ||
            msg.toLowerCase().includes("not found") ||
            msg.toLowerCase().includes("already") ||
            msg.toLowerCase().includes("not enough")
        ) {
            type = "danger";
        }
        showAlert(msg || ":white_check_mark: Customer added successfully!", type);
        clearForm('cname', 'cphone');
    })
    .catch(err => showAlert("Error adding customer: " + data.name, "danger"));
}

// Buy Product
function buyProduct() {
    const bname = document.getElementById("bname");
    const bproduct = document.getElementById("bproduct");
    const bqty = document.getElementById("bqty");
    
    if (!bname || !bproduct || !bqty) {
        showAlert("Form elements not found", "danger");
        return;
    }

    const customerName = bname.value.trim();
    const productName = bproduct.value.trim();
    const quantity = Number(bqty.value);

    if (!customerName || !productName || isNaN(quantity) || quantity < 1) {
        showAlert("Please fill all fields correctly", "danger");
        return;
    }

    const url = `${API_BASE}/buy?customerName=${encodeURIComponent(customerName)}&productName=${encodeURIComponent(productName)}&quantity=${quantity}`;
    
    fetch(url, { method: "POST" })
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}: ${res.statusText}`);
        return res.text();
    })
    .then(msg => {
        let type = "success";

        if (
            msg.toLowerCase().includes("invalid") ||
            msg.toLowerCase().includes("not found") ||
            msg.toLowerCase().includes("already") ||
            msg.toLowerCase().includes("not enough")
        ) {
            type = "danger";
        }
        showAlert(msg || ":white_check_mark: Purchase completed successfully!", type);
        clearForm('bname', 'bproduct', 'bqty');
    })
    .catch(err => showAlert("Purchase failed", "danger"));
}

// Load Products - ONLY for products.html
function loadProducts() {
    const table = document.getElementById("productTable");
    if (!table) return; // Don't run on other pages

    // Show loading
    table.innerHTML = '<tr><td colspan="4" class="text-center p-4"><i class="fas fa-spinner fa-spin fa-2x"></i> Loading...</td></tr>';

    fetch(`${API_BASE}/product-list`)
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return res.json();
    })
    .then(data => {
        table.innerHTML = `
            <thead class="table-dark">
                <tr><th>Name</th><th>Category</th><th>Price</th><th>Quantity</th></tr>
            </thead>
            <tbody>`;
        
        if (data.length === 0) {
            table.innerHTML += '<tr><td colspan="4" class="text-center p-4 text-muted">No products found</td></tr>';
        } else {
            data.forEach(p => {
                const qtyColor = (p.quantity || 0) > 0 ? 'text-success' : 'text-danger';
                table.innerHTML += `
                    <tr>
                        <td><strong>${p.productName || p.name || 'N/A'}</strong></td>
                        <td>${p.category || 'N/A'}</td>
                        <td><strong>$${Number(p.price || 0).toFixed(2)}</strong></td>
                        <td><span class="${qtyColor} fw-bold">${p.quantity || 0}</span></td>
                    </tr>`;
            });
        }
        table.innerHTML += '</tbody>';
    })
    .catch(err => {
        table.innerHTML = '<tr><td colspan="4" class="text-center p-4 text-danger">Error loading products</td></tr>';
        showAlert("Failed to load products", "danger");
    });
}

// Filter Products
function filterProducts() {
    const filterCategory = document.getElementById("filterCategory");
    if (!filterCategory) return;
    
    const category = filterCategory.value.trim();
    if (!category) return loadProducts();
    
    const table = document.getElementById("productTable");
    if (!table) return;

    table.innerHTML = '<tr><td colspan="4" class="text-center p-4"><i class="fas fa-search fa-spin"></i> Filtering...</td></tr>';

    fetch(`${API_BASE}/product/category?category=${encodeURIComponent(category)}`)
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return res.json();
    })
    .then(data => {
        table.innerHTML = `
            <thead class="table-dark">
                <tr><th>Name</th><th>Category</th><th>Price</th><th>Quantity</th></tr>
            </thead>
            <tbody>`;
        
        if (data.length === 0) {
            table.innerHTML += '<tr><td colspan="4" class="text-center p-4 text-muted">No products found for "' + category + '"</td></tr>';
        } else {
            data.forEach(p => {
                table.innerHTML += `
                    <tr>
                        <td><strong>${p.productName || p.name || 'N/A'}</strong></td>
                        <td><span class="badge bg-primary">${p.category}</span></td>
                        <td><strong>$${Number(p.price || 0).toFixed(2)}</strong></td>
                        <td><span class="${(p.quantity || 0) > 0 ? 'text-success' : 'text-danger'} fw-bold">${p.quantity || 0}</span></td>
                    </tr>`;
            });
        }
        table.innerHTML += '</tbody>';
    })
    .catch(err => {
        table.innerHTML = '<tr><td colspan="4" class="text-center p-4 text-danger">Filter error</td></tr>';
        showAlert("Filter failed", "danger");
    });
}

// Load Customers - ONLY for purchases.html
function loadCustomers() {
    const table = document.getElementById("customerTable");
    if (!table) return; // Don't run on other pages

    table.innerHTML = '<tr><td colspan="3" class="text-center p-4"><i class="fas fa-spinner fa-spin fa-2x"></i> Loading...</td></tr>';

    fetch(`${API_BASE}/customer-list`)
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return res.json();
    })
    .then(data => {
        table.innerHTML = `
            <thead class="table-dark">
                <tr><th>ID</th><th>Customer Name</th><th>Phone</th></tr>
            </thead>
            <tbody>`;
        
        if (data.length === 0) {
            table.innerHTML += '<tr><td colspan="3" class="text-center p-4 text-muted">No customers found</td></tr>';
        } else {
            data.forEach(c => {
                table.innerHTML += `
                    <tr>
                        <td><span class="badge bg-secondary">${c.customerID || c.id || 'N/A'}</span></td>
                        <td><strong>${c.customerName || c.name || 'N/A'}</strong></td>
                        <td>${c.phoneNo || c.phone || 'N/A'}</td>
                    </tr>`;
            });
        }
        table.innerHTML += '</tbody>';
    })
    .catch(err => {
        table.innerHTML = '<tr><td colspan="3" class="text-center p-4 text-danger">Error loading customers</td></tr>';
        showAlert("Failed to load customers", "danger");
    });
}

// Filter Customers
async function filterCustomers() {
    const filterCustomer = document.getElementById("filterCustomer");
    if (!filterCustomer) return;
    
    const name = filterCustomer.value.trim();
    if (!name) return loadCustomers();
    
    const table = document.getElementById("customerTable");
    if (!table) return;

    table.innerHTML = '<tr><td colspan="3" class="text-center p-4"><i class="fas fa-search fa-spin"></i> Filtering...</td></tr>';

    try {
        const res = await fetch(`${API_BASE}/customer/info?customerName=${encodeURIComponent(name)}`);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        
        renderCustomerTable(table, data, name);
    } catch (err) {
        table.innerHTML = '<tr><td colspan="3" class="text-center p-4 text-danger">Filter error</td></tr>';
        showAlert("Filter failed", "danger");
    }
}

// Load Purchase History
function loadPurchases() {
    const table = document.getElementById("purchaseTable");
    if (!table) return;

    // Show loading
    table.innerHTML = '<tr><td colspan="4" class="text-center p-4"><i class="fas fa-spinner fa-spin fa-2x"></i> Loading...</td></tr>';

    fetch(`${API_BASE}/customer-purchase`)
    .then(res => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return res.json();
    })
    .then(data => {
        table.innerHTML = `
            <thead class="table-dark">
                <tr><th>Customer Name</th><th>Product Name</th><th>Category</th><th>Quantity</th><th>Date</th></tr>
            </thead>
            <tbody>`;
        
        if (data.length === 0) {
            table.innerHTML += '<tr><td colspan="4" class="text-center p-4 text-muted">No products found</td></tr>';
        } else {
            data.forEach(p => {
                const qtyColor = (p.quantity || 0) > 0 ? 'text-success' : 'text-danger';
                table.innerHTML += `
                    <tr>
                        <td>${p.customer?.name || 'N/A'}</td>
                        <td><strong>${p.product?.name || p.name || 'N/A'}</strong></td>
                        <td>${p.product?.category || 'N/A'}</td>
                        <td><span class="${qtyColor} fw-bold">${p.quantity || 0}</span></td>
                        <td>${p.purchaseDate || 'N/A'}</td>
                    </tr>`;
            });
        }
        table.innerHTML += '</tbody>';
    })
    .catch(err => {
        table.innerHTML = '<tr><td colspan="4" class="text-center p-4 text-danger">Error loading products</td></tr>';
        showAlert("Failed to load products", "danger");
    });
}

// Filter Purchases
async function filterPurchases() {
    const filterCustomer = document.getElementById("filterPurchase");
    if (!filterCustomer) return;
    
    const name = filterCustomer.value.trim();
    if (!name) return loadCustomers();
    
    const table = document.getElementById("purchaseTable");
    if (!table) return;

    table.innerHTML = '<tr><td colspan="3" class="text-center p-4"><i class="fas fa-search fa-spin"></i> Filtering...</td></tr>';

    try {
        const res = await fetch(`${API_BASE}/customer/purchase?customerName=${encodeURIComponent(name)}`);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        
        renderPurchases(table, data, name);
    } catch (err) {
        table.innerHTML = '<tr><td colspan="3" class="text-center p-4 text-danger">Filter error</td></tr>';
        showAlert("Filter failed: " + err.message, "danger");
    }
}

// Helper function for customers
function renderCustomerTable(table, customers, searchTerm = null) {
    const rows = customers.map(c => `
        <tr>
            <td><span class="badge bg-secondary">${c.customerID || c.id || 'N/A'}</span></td>
            <td><strong>${c.customerName || c.name || 'N/A'}</strong></td>
            <td>${c.phoneNo || c.phone || 'N/A'}</td>
        </tr>
    `).join('');

    const emptyMessage = searchTerm 
        ? `No customers found for "${searchTerm}"`
        : 'No customers found';

    table.innerHTML = `
        <thead class="table-dark">
            <tr><th>ID</th><th>Customer Name</th><th>Phone</th></tr>
        </thead>
        <tbody>
            ${customers.length === 0 
                ? `<tr><td colspan="3" class="text-center p-4 text-muted">${emptyMessage}</td></tr>`
                : rows
            }
        </tbody>
    `;
}

// Helper function for purchases
function renderPurchases(table, customers, searchTerm = null) {
    const rows = customers.map(c => `
        <tr>
            <td><strong>${c.customer?.name || c.name || 'N/A'}</strong></td>
            <td>${c.product?.name || c.product || 'N/A'}</td>
            <td>${c.product?.category || 'N/A'}</td>
            <td>${Number(c.quantity || 0)}</td>
            <td>${c.purchaseDate
            ? new Date(c.purchaseDate).toLocaleDateString()
            : 'N/A'}</td>
        </tr>
    `).join('');

    const emptyMessage = searchTerm 
        ? `No customers found for "${searchTerm}"`
        : 'No customers found';

    table.innerHTML = `
        <thead class="table-dark">
            <tr><th>Customer Name</th><th>Product Name</th><th>Category</th><th>Quantity</th><th>Date</th></tr>
        </thead>
        <tbody>
            ${customers.length === 0 
                ? `<tr><td colspan="3" class="text-center p-4 text-muted">${emptyMessage}</td></tr>`
                : rows
            }
        </tbody>
    `;
}

// Clear form fields
function clearForm(...ids) {
    ids.forEach(id => {
        const el = document.getElementById(id);
        if (el) el.value = '';
    });
}

// FIXED - Only auto-load on table pages
document.addEventListener('DOMContentLoaded', function() {
    // Only load data if we're on a table page
    if (document.getElementById('productTable')) {
        loadProducts();
    }
    if (document.getElementById('customerTable')) {
        loadCustomers();
    }
    if (document.getElementById('purchaseTable')) {
        loadPurchases();
    }
});