import { useState, useEffect } from 'react';
import type { Product } from '../services/productService';
import { productService } from '../services/productService';
import { authService } from '../services/authService';
import './ProductList.css';

function ProductList() {
  const [products, setProducts] = useState<Product[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [showForm, setShowForm] = useState(false);
  const [editingProduct, setEditingProduct] = useState<Product | null>(null);
  
  const [formData, setFormData] = useState<Product>({
    name: '',
    price: 0,
    description: ''
  });

  useEffect(() => {
    loadProducts();
  }, []);

  const loadProducts = async () => {
    setLoading(true);
    setError('');
    try {
      const data = await productService.getAll();
      setProducts(data);
    } catch (err: any) {
      setError('Erro ao carregar produtos: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError('');
    
    try {
      if (editingProduct?.id) {
        await productService.update(editingProduct.id, formData);
      } else {
        await productService.create(formData);
      }
      
      resetForm();
      loadProducts();
    } catch (err: any) {
      setError('Erro ao salvar produto: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEdit = (product: Product) => {
    setEditingProduct(product);
    setFormData({
      name: product.name,
      price: product.price,
      description: product.description || ''
    });
    setShowForm(true);
  };

  const handleDelete = async (id: number) => {
    if (!confirm('Deseja realmente excluir este produto?')) return;
    
    setError('');
    try {
      await productService.delete(id);
      loadProducts();
    } catch (err: any) {
      setError('Erro ao excluir produto: ' + (err.response?.data?.message || err.message));
    }
  };

  const resetForm = () => {
    setFormData({ name: '', price: 0, description: '' });
    setEditingProduct(null);
    setShowForm(false);
  };

  const handleLogout = () => {
    authService.logout();
    window.location.reload();
  };

  return (
    <div className="product-container">
      <header className="header">
        <h1>📦 Gerenciamento de Produtos</h1>
        <button onClick={handleLogout} className="btn-logout">
          Sair
        </button>
      </header>

      {error && <div className="error-banner">{error}</div>}

      <div className="actions">
        <button 
          onClick={() => setShowForm(!showForm)} 
          className="btn-primary"
        >
          {showForm ? '❌ Cancelar' : '➕ Novo Produto'}
        </button>
      </div>

      {showForm && (
        <div className="product-form">
          <h2>{editingProduct ? '✏️ Editar Produto' : '➕ Novo Produto'}</h2>
          <form onSubmit={handleSubmit}>
            <div className="form-row">
              <div className="form-group">
                <label>Nome *</label>
                <input
                  type="text"
                  value={formData.name}
                  onChange={(e) => setFormData({...formData, name: e.target.value})}
                  required
                  placeholder="Nome do produto"
                />
              </div>

              <div className="form-group">
                <label>Preço *</label>
                <input
                  type="number"
                  step="0.01"
                  value={formData.price}
                  onChange={(e) => setFormData({...formData, price: parseFloat(e.target.value)})}
                  required
                  placeholder="0.00"
                />
              </div>
            </div>

            <div className="form-group">
              <label>Descrição</label>
              <textarea
                value={formData.description}
                onChange={(e) => setFormData({...formData, description: e.target.value})}
                placeholder="Descrição opcional do produto"
                rows={3}
              />
            </div>

            <div className="form-actions">
              <button type="submit" className="btn-success">
                {editingProduct ? '💾 Atualizar' : '➕ Criar'}
              </button>
              <button type="button" onClick={resetForm} className="btn-secondary">
                Cancelar
              </button>
            </div>
          </form>
        </div>
      )}

      {loading ? (
        <div className="loading">Carregando produtos...</div>
      ) : products.length === 0 ? (
        <div className="empty-state">
          <p>📭 Nenhum produto cadastrado</p>
          <p>Clique em "Novo Produto" para começar</p>
        </div>
      ) : (
        <div className="product-grid">
          {products.map((product) => (
            <div key={product.id} className="product-card">
              <div className="product-header">
                <h3>{product.name}</h3>
                <span className="product-price">
                  R$ {product.price.toFixed(2)}
                </span>
              </div>
              
              {product.description && (
                <p className="product-description">{product.description}</p>
              )}
              
              <div className="product-actions">
                <button 
                  onClick={() => handleEdit(product)}
                  className="btn-edit"
                  title="Editar"
                >
                  ✏️
                </button>
                <button 
                  onClick={() => handleDelete(product.id!)}
                  className="btn-delete"
                  title="Excluir"
                >
                  🗑️
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default ProductList;
