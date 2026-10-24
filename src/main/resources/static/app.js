(() => {
  const themeButton = document.getElementById('themeToggle');
  themeButton?.addEventListener('click', () => {
    document.body.classList.toggle('dark');
    themeButton.textContent = document.body.classList.contains('dark') ? '☀' : '☾';
  });

  const menuButton = document.getElementById('menuToggle');
  const nav = document.getElementById('navLinks');
  menuButton?.addEventListener('click', () => {
    nav?.classList.toggle('open');
    menuButton.textContent = nav?.classList.contains('open') ? '✕' : '☰';
  });
  nav?.querySelectorAll('a').forEach(a => a.addEventListener('click', () => nav.classList.remove('open')));

  const reg = document.getElementById('registerForm');
  reg?.addEventListener('submit', e => {
    e.preventDefault();
    const message = document.getElementById('formMessage');
    const p = document.getElementById('regPassword')?.value;
    const c = document.getElementById('confirmPassword')?.value;
    if (p !== c) {
      message.textContent = 'Passwords do not match. Please check and try again.';
      message.className = 'form-message error';
      return;
    }
    message.textContent = 'UI preview only: account creation is not connected yet. Next we will connect Spring Security and MySQL.';
    message.className = 'form-message';
  });

  const login = document.getElementById('loginForm');
  login?.addEventListener('submit', e => {
    e.preventDefault();
    const message = document.getElementById('formMessage');
    message.textContent = 'UI preview only: login is not connected yet. Next we will connect Spring Security and MySQL.';
    message.className = 'form-message';
  });

  document.getElementById('googleLogin')?.addEventListener('click', () => {
    const message = document.getElementById('formMessage');
    if (message) {
      message.textContent = 'Google sign-in will work after OAuth setup is configured.';
      message.className = 'form-message';
    } else {
      alert('Google sign-in will work after OAuth setup is configured.');
    }
  });

  const carbonForm = document.getElementById('carbonForm');
  carbonForm?.addEventListener('submit', e => {
    e.preventDefault();
    const transport = Number(document.getElementById('transport')?.value || 0);
    const electricity = Number(document.getElementById('electricity')?.value || 0);
    const result = (transport * 0.21 + electricity * 0.82).toFixed(1);
    const out = document.getElementById('carbonResult');
    if (out) out.textContent = `Illustrative estimate: ${result} kg CO₂e for the selected inputs. This demo uses simplified factors and is not an official measurement.`;
  });
})();
