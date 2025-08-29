<!-- Campo de busca -->
<input type="text" id="search-input" oninput="searchProducts()" placeholder="Pesquisar produtos...">

<!-- Exemplo de produtos -->
<div class="product" data-name="Camisa Vermelha">Camisa Vermelha</div>
<div class="product" data-name="Calça Azul">Calça Azul</div>
<div class="product" data-name="Boné Preto">Boné Preto</div>

<script>
  function searchProducts() {
    // Pegando o texto digitado no campo e convertendo para minúsculo
    const query = document.getElementById('search-input').value.toLowerCase().trim();
    
    // Selecionando todos os elementos com a classe .product
    const products = document.querySelectorAll('.product');

    // Para cada produto...
    products.forEach(product => {
      // Pegando o valor do atributo data-name e convertendo para minúsculo
      const name = product.getAttribute('data-name').toLowerCase();

      // Se o nome do produto inclui o texto digitado ou se o campo está vazio, mostra o produto
      if (!query || name.includes(query)) {
        product.style.display = '';
      } else {
        // Se não incluir, esconde o produto
        product.style.display = 'none';
      }
    });
  }
</script>
