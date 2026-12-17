const form = document.getElementById('register-form');

const username = document.getElementById('username');
const password = document.getElementById('password');
const confirmPassword = document.getElementById('confirm-password');
const email = document.getElementById('email');

let userValid = false;
let passValid = false;
let confirmPassValid = false;
let emailValid = false;

/*
 * 用户名校验
*/
// username获得焦点提示
username.addEventListener('focus', function(){
    const msg = document.getElementById('msg-username');
    msg.textContent = '用户名需为3～16位字母、数字或下划线。';
});

// username校验
username.addEventListener('blur', function(){
    const val = username.value;
    const msg = document.getElementById('msg-username');
    if(val === ''){
        msg.textContent = '请输入用户名!';
        msg.className = 'msg error';
        userValid = false;
    }
    else if(!/^\w{3,16}$/.test(val)){
        msg.textContent = '格式错误，用户名需为3～16位字母、数字或下划线。';
        userValid = false;
        msg.className = 'msg error';
    }
    else{
        msg.textContent = '格式正确';
        userValid = true;
        msg.className = 'msg success';
    }
});

/*
 * 密码校验
*/
// password获得焦点提示
password.addEventListener('focus', function(){
    const msg = document.getElementById('msg-password');
    msg.textContent = '密码需为6~20位，且不能含空格。';
});

// password校验
password.addEventListener('blur', function(){
    const val = password.value;
    const msg = document.getElementById('msg-password');
    if(val === ''){
        msg.textContent = '请输入密码!';
        msg.className = 'msg error';
        passValid = false;
    }
    else if(!/^\w{6,20}$/.test(val)){
        msg.textContent = '格式错误，密码需为6~20位，且不能含空格。';
        passValid = false;
        msg.className = 'msg error';
    }
    else{
        msg.textContent = '格式正确';
        passValid = true;
        msg.className = 'msg success';
    }
});


/*
 * 确认密码校验
*/
//confirmPassword获得焦点提示
confirmPassword.addEventListener('focus', function(){
    const msg = document.getElementById('msg-confirm-password');
    msg.textContent = '请确认密码。';
});

// confirmPassword校验
confirmPassword.addEventListener('blur', function(){
    const val = confirmPassword.value;
    const msg = document.getElementById('msg-confirm-password');
    if(val === ''){
        msg.textContent = '请确认密码!';
        msg.className = 'msg error';
        confirmPassValid = false;
    }
    else if(val != password.value){
        msg.textContent = '两次密码不一致!';
        msg.className = 'msg error';
        confirmPassValid = false;
    }
    else{
        msg.textContent = '格式正确';
        confirmPassValid = true;
        msg.className = 'msg success';
    }
});

/*
 * 邮箱校验
*/  
email.addEventListener('focus', function(){
    const msg = document.getElementById('msg-email');
    msg.textContent = '请输入正确的邮箱格式。';
});

email.addEventListener('blur', function(){
    const val = email.value;
    const msg = document.getElementById('msg-email');
    if(val === ''){
        msg.textContent = '请输入邮箱!';
        msg.className = 'msg error';
        emailValid = false;
    }
    else if(!/^[a-zA-Z0-9]+@[a-zA-Z0-9]+\.com$/.test(val)){
        msg.textContent = '格式错误，邮箱格式错误,例如 student@example.com';
        emailValid = false;
        msg.className = 'msg error';
    }
    else{
        msg.textContent = '格式正确';
        emailValid = true;
        msg.className = 'msg success';
    }
});

/*
 * 提交校验
*/
form.addEventListener('submit', function(event){
    if(!userValid || !passValid || !confirmPassValid || !emailValid){
        event.preventDefault();
        const msg = document.getElementById('msg-submit');
        msg.textContent = '请填写完整信息！';
        msg.className = 'msg error';
        return;
    }
    // 不调用 preventDefault()，表单正常提交
    const msg = document.getElementById('msg-submit');
    msg.textContent = '正在提交注册信息…';
    msg.className = 'msg success';
});




