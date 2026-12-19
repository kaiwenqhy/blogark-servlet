
 document.addEventListener('click', function (event) {
     const btn = event.target.closest('#changeTheme');
     if (!btn) {
         return;
     }
     // 有 night 就移除，没有就加上
     document.body.classList.toggle('night');
 });