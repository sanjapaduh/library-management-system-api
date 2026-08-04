import { initSlider } from "./slider.js";
import { initBookSlider } from "./book-slider.js";
import { initAddBookModal } from "./add-book-modal.js";

document.addEventListener('DOMContentLoaded', () => {
    try { initSlider(); } catch (e) { console.warn('Slider init failed', e); }
    try { initBookSlider(); } catch (e) { console.warn('Book slider init failed', e); }
    try { initAddBookModal(); } catch (e) { console.warn('Add book modal init failed', e); }
});

