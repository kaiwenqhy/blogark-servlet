 const changeThemeBtn = document.getElementById('changeTheme');
        
        changeThemeBtn.onclick = function() {
            //查看是否有黑天元素
            if (document.body.classList.contains('night')) {
                //如果有，移除黑天元素
                document.body.classList.remove('night');
            } else {
                //如果没有，添加黑天元素
                document.body.classList.add('night');
            }
        }