// Menu mobile
const navLinks = document.getElementById('navLinks');
document.getElementById('navToggle').addEventListener('click', () => navLinks.classList.toggle('open'));
navLinks.addEventListener('click', e => { if (e.target.tagName === 'A') navLinks.classList.remove('open'); });

// Tandai menu aktif saat scroll
const links = [...navLinks.querySelectorAll('a')];
const sections = links.map(a => document.querySelector(a.getAttribute('href')));
const io = new IntersectionObserver(entries => {
  entries.forEach(en => {
    if (en.isIntersecting) {
      links.forEach(l => l.classList.toggle('active', l.getAttribute('href') === '#' + en.target.id));
    }
  });
}, { rootMargin: '-45% 0px -50% 0px' });
sections.forEach(s => s && io.observe(s));

// Formulir kontak -> POST /api/contact
const form = document.getElementById('contactForm');
const status = document.getElementById('formStatus');

form.addEventListener('submit', async e => {
  e.preventDefault();
  form.querySelectorAll('.err').forEach(el => el.textContent = '');
  form.querySelectorAll('input,textarea').forEach(el => el.classList.remove('invalid'));
  status.className = 'form__status';
  status.textContent = 'Mengirim...';

  const data = Object.fromEntries(new FormData(form));
  try {
    const res = await fetch('/api/contact', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data)
    });
    const body = await res.json().catch(() => ({}));
    if (res.status === 201) {
      status.textContent = 'Pesan berhasil dikirim. Terima kasih!';
      status.classList.add('ok');
      form.reset();
    } else if (res.status === 400 && body.errors) {
      Object.entries(body.errors).forEach(([field, msg]) => {
        const err = form.querySelector(`.err[data-for="${field}"]`);
        if (err) err.textContent = msg;
        const input = form.elements[field];
        if (input) input.classList.add('invalid');
      });
      status.textContent = 'Periksa kembali isian yang ditandai.';
      status.classList.add('fail');
    } else {
      throw new Error('status ' + res.status);
    }
  } catch (err) {
    status.textContent = 'Pesan belum terkirim. Coba lagi sebentar lagi.';
    status.classList.add('fail');
  }
});
