/* Live search on the shop page. Works on the products already on screen,
   and runs again after the category filter replaces them. */
var shop = (function () {
    var input = document.getElementById('find');

    function apply() {
        if (!input) { return; }
        var words = input.value.trim().toLowerCase().split(/\s+/);
        var shown = 0;
        document.querySelectorAll('.product').forEach(function (el) {
            var text = el.dataset.find.toLowerCase();
            var match = words.every(function (w) { return text.indexOf(w) !== -1; });
            el.hidden = !match;
            if (match) { shown++; }
        });
        document.getElementById('nomatch').hidden = shown > 0;
    }

    if (input) { input.addEventListener('input', apply); apply(); }
    return { onFilter: function (e) { if (e.status === 'success') { apply(); } } };
})();
