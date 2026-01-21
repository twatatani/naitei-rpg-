window.addEventListener('DOMContentLoaded', () => {
    const section = document.querySelector('.cherry-blossom-container');

    // --- 1. 桜を降らせる処理 ---
    const createPetal = () => {
        const petalEl = document.createElement('span');
        petalEl.className = 'petal';
        
        const minSize = 10;
        const maxSize = 15;
        const size = Math.random() * (maxSize + 1 - minSize) + minSize;
        
        petalEl.style.width = `${size}px`;
        petalEl.style.height = `${size}px`;
        petalEl.style.left = Math.random() * window.innerWidth + 'px';
        
        section.appendChild(petalEl);

        setTimeout(() => {
            petalEl.remove();
        }, 10000);
    };

    setInterval(createPetal, 300);

	setTimeout(() => {
	        const curtain = document.getElementById('fade-curtain');
	        if (curtain) {
	            curtain.classList.add('is-active'); 
	            setTimeout(() => {
	                window.location.href = "/ending";
	            }, 3500); 
	        }
	    }, 500);
});