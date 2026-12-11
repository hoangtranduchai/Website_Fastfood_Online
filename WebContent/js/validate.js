// Xac nhan truoc khi xoa 1 ban ghi hoac huy don
function confirmAction(message) {
    return confirm(message);
}

// Chon / bo chon tat ca checkbox xoa nhieu
function toggleAllCheckboxes(sourceCheckbox, checkboxName) {
    var checkboxes = document.getElementsByName(checkboxName);
    for (var i = 0; i < checkboxes.length; i++) {
        checkboxes[i].checked = sourceCheckbox.checked;
    }
}

// Kiem tra co it nhat 1 checkbox duoc tich truoc khi gui form Xoa nhieu
function validateMultiDelete(checkboxName) {
    var checkboxes = document.getElementsByName(checkboxName);
    var count = 0;
    for (var i = 0; i < checkboxes.length; i++) {
        if (checkboxes[i].checked) {
            count++;
        }
    }
    if (count === 0) {
        alert("Vui lòng tích chọn ít nhất 1 mục để xóa!");
        return false;
    }
    return confirm("Bạn có chắc muốn xóa " + count + " mục đã chọn không?");
}

// Kiem tra form Dang nhap
function validateLoginForm() {
    var f = document.frmLogin;
    if (f.username.value.trim() === "" || f.password.value.trim() === "") {
        alert("Vui lòng nhập đầy đủ Tên đăng nhập và Mật khẩu!");
        return false;
    }
    return true;
}

// Kiem tra form Dang ky
function validateRegisterForm() {
    var f = document.frmRegister;
    if (f.username.value.trim() === "" || f.password.value.trim() === "" || f.fullname.value.trim() === "") {
        alert("Vui lòng nhập đầy đủ Tên đăng nhập, Mật khẩu và Họ tên!");
        return false;
    }
    if (f.password.value.length < 4) {
        alert("Mật khẩu phải có ít nhất 4 ký tự!");
        return false;
    }
    if (f.password.value !== f.confirmPassword.value) {
        alert("Mật khẩu nhập lại không khớp!");
        return false;
    }
    return true;
}

// Kiem tra form Them / Sua Mon an
function validateProductForm() {
    var f = document.frmProduct;
    if (f.name.value.trim() === "") {
        alert("Vui lòng nhập tên món ăn!");
        return false;
    }
    var price = parseFloat(f.price.value);
    if (isNaN(price) || price <= 0) {
        alert("Giá món ăn phải là số lớn hơn 0!");
        return false;
    }
    return true;
}

// Kiem tra form Dat hang (Checkout)
function validateCheckoutForm() {
    var f = document.frmCheckout;
    if (f.customerName.value.trim() === "" || f.phone.value.trim() === "" || f.address.value.trim() === "") {
        alert("Vui lòng nhập đầy đủ Họ tên người nhận, Số điện thoại và Địa chỉ giao hàng!");
        return false;
    }
    return true;
}

// Kiem tra form Doi mat khau
function validateChangePasswordForm() {
    var f = document.frmChangePass;
    if (f.oldPassword.value.trim() === "" || f.newPassword.value.trim() === "") {
        alert("Vui lòng nhập mật khẩu cũ và mật khẩu mới!");
        return false;
    }
    if (f.newPassword.value.length < 4) {
        alert("Mật khẩu mới phải có ít nhất 4 ký tự!");
        return false;
    }
    if (f.newPassword.value !== f.confirmPassword.value) {
        alert("Xác nhận mật khẩu mới không khớp!");
        return false;
    }
    return true;
}