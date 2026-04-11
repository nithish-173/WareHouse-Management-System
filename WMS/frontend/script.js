document.addEventListener('DOMContentLoaded', () => {

  // Modal Logic
  const addModal = document.getElementById('addModal');
  const openAddModalBtn = document.getElementById('openAddModalBtn');
  const closeModalBtn = document.getElementById('closeModalBtn');
  const cancelModalBtn = document.getElementById('cancelModalBtn');

  // Open modal (Dashboard also has an add Btn)
  const dashboardAddBtn = document.getElementById('addBtn');
  if (dashboardAddBtn) {
    dashboardAddBtn.addEventListener('click', () => {
      // In a real app we might open the same modal or redirect
      window.location.href = 'inventory.html?openModal=true';
    });
  }

  if (openAddModalBtn && addModal) {
    openAddModalBtn.addEventListener('click', () => {
      addModal.classList.add('active');
    });
  }

  // Check URL params to immediately open modal
  const urlParams = new URLSearchParams(window.location.search);
  if (urlParams.get('openModal') === 'true' && addModal) {
    addModal.classList.add('active');
  }

  const closeModal = () => {
    if(addModal) addModal.classList.remove('active');
  };

  if (closeModalBtn) closeModalBtn.addEventListener('click', closeModal);
  if (cancelModalBtn) cancelModalBtn.addEventListener('click', closeModal);

  // Close modal when clicking completely outside the modal body
  if (addModal) {
    addModal.addEventListener('click', (e) => {
      if (e.target === addModal) {
        closeModal();
      }
    });
  }

  // ---- Table Filtering (Category + Search) ----
  const filterTable = () => {
    const tbody = document.getElementById('inventoryTableBody');
    if (!tbody) return;

    const selectedCat = document.getElementById('selectedCategory')?.innerText?.trim() || 'All Categories';
    const searchVal = document.querySelector('.search-box input')?.value?.trim().toLowerCase() || '';

    const rows = tbody.querySelectorAll('tr');
    let visibleCount = 0;

    rows.forEach(row => {
      // Category is in the 3rd <td> inside a .badge element
      const catCell = row.querySelector('td:nth-child(3) .badge');
      const rowCategory = catCell ? catCell.innerText.trim() : '';

      // Name is in td:nth-child(1) span, SKU in td:nth-child(2)
      const nameEl = row.querySelector('td:nth-child(1) span');
      const skuEl  = row.querySelector('td:nth-child(2)');
      const rowName = nameEl ? nameEl.innerText.toLowerCase() : '';
      const rowSku  = skuEl  ? skuEl.innerText.toLowerCase()  : '';

      const matchesCat    = selectedCat === 'All Categories' || rowCategory === selectedCat;
      const matchesSearch = !searchVal || rowName.includes(searchVal) || rowSku.includes(searchVal);

      if (matchesCat && matchesSearch) {
        row.style.display = '';
        visibleCount++;
      } else {
        row.style.display = 'none';
      }
    });

    // Update footer count
    const footer = document.querySelector('.table-footer span:first-child');
    if (footer) {
      const label = selectedCat !== 'All Categories' ? ` in "${selectedCat}"` : '';
      footer.innerText = `Showing ${visibleCount} product${visibleCount !== 1 ? 's' : ''}${label}`;
    }
  };

  // Dropdown Logic
  const categoryFilter = document.getElementById('categoryFilter');
  if (categoryFilter) {
    const categoryBtn = document.getElementById('categoryBtn');
    const dropdownItems = categoryFilter.querySelectorAll('.dropdown-item');
    const selectedCategoryText = document.getElementById('selectedCategory');

    categoryBtn.addEventListener('click', (e) => {
      e.stopPropagation();
      categoryFilter.classList.toggle('active');
    });

    dropdownItems.forEach(item => {
      item.addEventListener('click', () => {
        // Update Active class
        dropdownItems.forEach(i => i.classList.remove('active'));
        item.classList.add('active');

        // Update Button Text
        selectedCategoryText.innerText = item.getAttribute('data-val');

        // Close Menu
        categoryFilter.classList.remove('active');

        // ✅ Filter table rows
        filterTable();
      });
    });

    // Close Dropdown if clicked outside
    document.addEventListener('click', (e) => {
      if (!categoryFilter.contains(e.target)) {
        categoryFilter.classList.remove('active');
      }
    });
  }

  // Search box live filtering
  const searchInput = document.querySelector('.search-box input');
  if (searchInput) {
    searchInput.addEventListener('input', filterTable);
  }

  // --- Stock Adjustment Real-Time Logic ---
  
  // 1. Reason Dropdown Logic (similar to category but for adjustment pages)
  const reasonDropdownContainer = document.getElementById('reasonDropdownContainer');
  if (reasonDropdownContainer) {
    const reasonBtn = document.getElementById('reasonBtn');
    const dropdownItems = reasonDropdownContainer.querySelectorAll('.dropdown-item');
    const selectedReasonText = document.getElementById('selectedReason');
    const reasonInput = document.getElementById('reasonInput');

    reasonBtn.addEventListener('click', (e) => {
      e.stopPropagation();
      reasonDropdownContainer.classList.toggle('active');
    });

    dropdownItems.forEach(item => {
      item.addEventListener('click', () => {
        dropdownItems.forEach(i => i.classList.remove('active'));
        item.classList.add('active');
        
        const val = item.getAttribute('data-val');
        if (val) {
          selectedReasonText.innerText = val;
          selectedReasonText.classList.remove('text-muted');
          reasonInput.value = val;
        } else {
          selectedReasonText.innerText = 'Select a reason...';
          selectedReasonText.classList.add('text-muted');
          reasonInput.value = '';
        }
        reasonDropdownContainer.classList.remove('active');
      });
    });

    document.addEventListener('click', (e) => {
      if (!reasonDropdownContainer.contains(e.target)) {
        reasonDropdownContainer.classList.remove('active');
      }
    });
  }

  // --- Generic Dropdown Helper ---
  const initDropdown = (containerId, btnId, textId, hiddenInputId) => {
    const container = document.getElementById(containerId);
    if (!container) return;

    const btn = document.getElementById(btnId);
    const text = document.getElementById(textId);
    const hiddenInput = document.getElementById(hiddenInputId);
    const items = container.querySelectorAll('.dropdown-item');

    btn.addEventListener('click', (e) => {
      e.stopPropagation();
      container.classList.toggle('active');
    });

    items.forEach(item => {
      item.addEventListener('click', () => {
        items.forEach(i => i.classList.remove('active'));
        item.classList.add('active');
        
        const val = item.getAttribute('data-val');
        if (val) {
          text.innerText = val;
          text.classList.remove('text-muted');
          hiddenInput.value = val;
        } else {
          text.innerText = 'Select...';
          text.classList.add('text-muted');
          hiddenInput.value = '';
        }
        container.classList.remove('active');
      });
    });

    document.addEventListener('click', (e) => {
      if (!container.contains(e.target)) {
        container.classList.remove('active');
      }
    });
  };

  // Initialize Modal Dropdowns
  initDropdown('modalCategoryDropdown', 'modalCategoryBtn', 'selectedModalCategory', 'productCategory');
  initDropdown('modalLocationDropdown', 'modalLocationBtn', 'selectedModalLocation', 'warehouseLocation');

  // 2. Form Submission and LocalStorage
  const adjustmentForm = document.getElementById('adjustmentForm');
  const recentAdjustmentsList = document.getElementById('recentAdjustmentsList');
  const clearLogBtn = document.getElementById('clearLogBtn');
  const productHint = document.getElementById('productHint');
  let adjustmentProducts = [];
  let adjustmentInventories = [];

  const timeAgo = (dateStr) => {
    const seconds = Math.floor((new Date() - new Date(dateStr)) / 1000);
    let interval = seconds / 3600;
    if (interval > 1) return Math.floor(interval) + " hours ago";
    interval = seconds / 60;
    if (interval > 1) return Math.floor(interval) + " minutes ago";
    return "Just now";
  };

  const renderAdjustments = () => {
    if (!recentAdjustmentsList) return;
    recentAdjustmentsList.innerHTML = '';
    const logs = JSON.parse(localStorage.getItem('wms_adjustments') || '[]');
    
    if (logs.length === 0) {
      recentAdjustmentsList.innerHTML = '<div class="text-muted" style="padding: 1rem; text-align: center;">No recent adjustments.</div>';
      return;
    }

    logs.forEach(log => {
      const isAdd = log.type === 'add';
      const iconClass = isAdd ? 'add' : 'remove';
      const sign = isAdd ? '+' : '-';
      const iconFa = isAdd ? 'fa-plus' : 'fa-minus';
      const amountColor = isAdd ? 'var(--success-color)' : 'var(--danger-color)';

      recentAdjustmentsList.innerHTML += `
        <div class="adj-list-item">
          <div class="flex align-center gap-4">
            <div class="adj-icon ${iconClass}">
              <i class="fa-solid ${iconFa}"></i>
            </div>
            <div>
              <div style="font-weight: 500;">${log.product}</div>
              <div class="text-muted" style="font-size: 0.85rem;">${log.reason}</div>
            </div>
          </div>
          <div style="text-align: right;">
            <div style="color: ${amountColor}; font-weight: 600;">${sign}${log.amount}</div>
            <div class="text-muted" style="font-size: 0.8rem;">${timeAgo(log.date)}</div>
          </div>
        </div>
      `;
    });
  };

  const populateProductHint = () => {
    if (!productHint || adjustmentProducts.length === 0) return;
    const preview = adjustmentProducts.slice(0, 3).map(product => `WH-${String(product.productId).padStart(3, '0')}: ${product.productName}`).join(' | ');
    productHint.innerText = `Type an existing product name or SKU like ${preview}.`;
  };

  const loadAdjustmentData = async () => {
    try {
      const [productsResponse, inventoryResponse] = await Promise.all([
        fetch('http://localhost:8080/api/products'),
        fetch('http://localhost:8080/api/inventory')
      ]);

      if (!productsResponse.ok || !inventoryResponse.ok) {
        throw new Error('Failed to fetch adjustment data');
      }

      adjustmentProducts = await productsResponse.json();
      adjustmentInventories = await inventoryResponse.json();
      populateProductHint();
    } catch (error) {
      console.error('Error loading adjustment data:', error);
      if (productHint) {
        productHint.innerText = 'Unable to load product list. Please ensure the backend is running.';
      }
    }
  };

  const formatSku = (id) => `WH-${String(id).padStart(3, '0')}`;

  const findProduct = (query) => {
    const normalized = query.trim().toLowerCase();
    if (!normalized) return null;

    const exactSkuMatch = adjustmentProducts.find(product => product.productSku && product.productSku.toLowerCase() === normalized);
    if (exactSkuMatch) return exactSkuMatch;

    const exactNameMatch = adjustmentProducts.find(product => product.productName.toLowerCase() === normalized);
    if (exactNameMatch) return exactNameMatch;

    return adjustmentProducts.find(product => product.productName.toLowerCase().includes(normalized));
  };

  // Initial Render
  if (recentAdjustmentsList) {
    if (!localStorage.getItem('wms_adjustments_init')) {
      const initialLogs = [
        { product: 'Laptop Computer', type: 'add', amount: '50', reason: 'Stock Received', date: new Date(Date.now() - 2 * 3600000).toISOString() },
        { product: 'Wireless Mouse', type: 'remove', amount: '30', reason: 'Sale/Order Fulfilled', date: new Date(Date.now() - 5 * 3600000).toISOString() },
        { product: 'USB-C Cable', type: 'add', amount: '5', reason: 'Return from Customer', date: new Date(Date.now() - 24 * 3600000).toISOString() }
      ];
      localStorage.setItem('wms_adjustments', JSON.stringify(initialLogs));
      localStorage.setItem('wms_adjustments_init', 'true');
    }
    renderAdjustments();
  }

  if (adjustmentForm) {
    adjustmentForm.addEventListener('submit', async (e) => {
      e.preventDefault();

      const productSearch = document.getElementById('productInput').value.trim();
      const type = document.querySelector('input[name="adjustmentType"]:checked').value;
      const amount = parseInt(document.getElementById('amountInput').value, 10);
      const reason = document.getElementById('reasonInput').value.trim();

      if (!productSearch || !amount || !reason) {
        alert('Please fill in all required fields, including Reason.');
        return;
      }

      const product = findProduct(productSearch);
      if (!product) {
        alert('Product not found. Use an existing product name or SKU.');
        return;
      }

      const inventory = adjustmentInventories.find(inv => inv.productId === product.productId);
      if (!inventory) {
        alert('No inventory record found for this product.');
        return;
      }

      const newQuantity = type === 'add'
        ? inventory.quantity + amount
        : inventory.quantity - amount;

      if (newQuantity < 0) {
        alert('Cannot remove more stock than available.');
        return;
      }

      const updatedInventory = {
        inventoryId: inventory.inventoryId,
        productId: inventory.productId,
        quantity: newQuantity,
        reorderLevel: inventory.reorderLevel,
        maximumStock: inventory.maximumStock,
        lastRestockDate: new Date().toISOString(),
        warehouseLocation: inventory.warehouseLocation
      };

      try {
        const response = await fetch(`http://localhost:8080/api/inventory/${inventory.inventoryId}`, {
          method: 'PUT',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(updatedInventory)
        });

        if (!response.ok) {
          const errorText = await response.text();
          throw new Error(errorText || 'Failed to update inventory');
        }

        const logs = JSON.parse(localStorage.getItem('wms_adjustments') || '[]');
        logs.unshift({
          product: product.productName,
          type,
          amount: String(amount),
          reason,
          date: new Date().toISOString()
        });
        localStorage.setItem('wms_adjustments', JSON.stringify(logs.slice(0, 10)));

        renderAdjustments();
        adjustmentForm.reset();
        document.getElementById('selectedReason').innerText = 'Select a reason...';
        document.getElementById('selectedReason').classList.add('text-muted');
        document.getElementById('reasonInput').value = '';
        await loadAdjustmentData();
        alert('Stock adjustment saved successfully.');
      } catch (error) {
        console.error('Adjustment error:', error);
        alert('Failed to save adjustment. Check backend status and try again.');
      }
    });
  }

  if (clearLogBtn) {
    clearLogBtn.addEventListener('click', () => {
      localStorage.setItem('wms_adjustments', '[]');
      renderAdjustments();
    });
  }

  if (window.location.pathname.includes('adjustment.html')) {
    loadAdjustmentData();
  }

  if (window.location.pathname.includes('inventory.html')) {
    loadInventoryData();
  }

  // Handle add product form submission
  const submitAddProduct = document.getElementById('submitAddProduct');
  if (submitAddProduct) {
    submitAddProduct.addEventListener('click', async () => {
      const form = document.getElementById('addProductForm');
      if (!form.checkValidity()) {
        form.reportValidity();
        return;
      }

      const productData = {
        productSku: document.getElementById('productSku').value,
        productName: document.getElementById('productName').value,
        description: document.getElementById('productDescription').value || '',
        price: parseFloat(document.getElementById('productPrice').value) || 0.0,
        supplierId: parseInt(document.getElementById('supplierId').value) || 1,
        category: document.getElementById('productCategory').value
      };

      try {
        const productResponse = await fetch('http://localhost:8080/api/products', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(productData)
        });

        if (!productResponse.ok) throw new Error('Failed to add product');

        const productResult = await productResponse.json();
        console.log('Product added:', productResult);

        // Now add inventory
        const inventoryData = {
          productId: productResult.productId || 1, // Assuming it returns the ID
          quantity: parseInt(document.getElementById('inventoryQuantity').value),
          reorderLevel: parseInt(document.getElementById('reorderLevel').value),
          maximumStock: parseInt(document.getElementById('maximumStock').value) || 100,
          warehouseLocation: document.getElementById('warehouseLocation').value
        };

        const inventoryResponse = await fetch('http://localhost:8080/api/inventory', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(inventoryData)
        });

        if (!inventoryResponse.ok) throw new Error('Failed to add inventory');

        console.log('Inventory added');

        // Close modal and reload data
        document.getElementById('addModal').classList.remove('active');
        form.reset();
        loadInventoryData();

      } catch (error) {
        console.error('Error adding product:', error);
        alert('Failed to add product. Please try again.');
      }
    });
  }

});

// Function to load inventory data from API
async function loadInventoryData() {
  try {
    const [inventoryResponse, productsResponse] = await Promise.all([
      fetch('http://localhost:8080/api/inventory'),
      fetch('http://localhost:8080/api/products')
    ]);

    if (!inventoryResponse.ok || !productsResponse.ok) {
      throw new Error('Failed to fetch data');
    }

    const inventories = await inventoryResponse.json();
    const products = await productsResponse.json();

    // Create product map for quick lookup
    const productMap = {};
    products.forEach(product => {
      productMap[product.productId] = product;
    });

    const tbody = document.getElementById('inventoryTableBody');
    tbody.innerHTML = '';

    inventories.forEach(inventory => {
      const product = productMap[inventory.productId];
      if (!product) return; // Skip if product not found

      const status = getStockStatus(inventory.quantity, inventory.reorderLevel, inventory.maximumStock);
      const statusBadge = getStatusBadge(status);
      const quantityText = inventory.quantity < inventory.reorderLevel ? 
        `<strong class="text-danger">${inventory.quantity}</strong>` : 
        `<strong>${inventory.quantity}</strong>`;

      const row = `
        <tr>
          <td>
            <div class="flex align-center gap-2">
              <div class="icon-box" style="width: 32px; height: 32px; font-size: 1rem;">
                <i class="fa-solid fa-box"></i>
              </div>
              <span style="font-weight: 500;">${product.productName}</span>
            </div>
          </td>
          <td class="text-muted">${product.productSku ? product.productSku : `WH-${String(inventory.productId).padStart(3, '0')}`}</td>
          <td><span class="badge badge-info">${product.category}</span></td>
          <td>${quantityText} <span class="text-muted" style="font-size: 0.85rem;">/ ${inventory.maximumStock}</span></td>
          <td>${statusBadge}</td>
          <td class="text-muted"><i class="fa-solid fa-location-dot" style="font-size: 0.8rem; margin-right: 4px;"></i> ${inventory.warehouseLocation}</td>
          <td class="text-muted">${new Date().toISOString().split('T')[0]}</td>
          <td>
            <div class="flex gap-2">
              <div class="action-icon edit"><i class="fa-solid fa-pen-to-square"></i></div>
              <div class="action-icon delete"><i class="fa-solid fa-trash"></i></div>
            </div>
          </td>
        </tr>
      `;
      tbody.innerHTML += row;
    });

    // Re-apply any active filter after rows are rendered
    if (typeof filterTable === 'function') filterTable();

  } catch (error) {
    console.error('Error loading inventory data:', error);
    // Fallback to sample data or show error
  }
}

function getStockStatus(quantity, reorderLevel, maxStock) {
  if (quantity <= reorderLevel) return 'Low Stock';
  if (quantity > maxStock) return 'Overstocked';
  return 'In Stock';
}

function getStatusBadge(status) {
  switch (status) {
    case 'Low Stock': return '<span class="badge badge-warning">Low Stock</span>';
    case 'Overstocked': return '<span class="badge badge-purple">Overstocked</span>';
    case 'In Stock': return '<span class="badge badge-success">In Stock</span>';
    default: return '<span class="badge">Unknown</span>';
  }
}
