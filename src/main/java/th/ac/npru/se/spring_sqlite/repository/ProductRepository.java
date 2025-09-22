package th.ac.npru.se.spring_sqlite.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import th.ac.npru.se.spring_sqlite.model.Product;

@Repository // ระบุว่าเป็น Component ที่ทำหน้าที่เกี่ยวกับ Data Access
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    // ใช้ Constructor Injection เพื่อฉีด JdbcTemplate เข้ามา
    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper ทำหน้าที่แปลงข้อมูลจาก ResultSet (แถวในตาราง) ไปเป็น Java Object
    private final RowMapper<Product> productRowMapper = (rs, rowNum) -> new Product(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getDouble("price")
    );

    // ดึงข้อมูลทั้งหมด
    public List<Product> findAll() {
        String sql = "SELECT id, name, price FROM products";
        return jdbcTemplate.query(sql, productRowMapper);
    }

    // ดึงข้อมูลด้วย ID
    public Optional<Product> findById(Integer id) {
        String sql = "SELECT id, name, price FROM products WHERE id = ?";
        try {
            Product product = jdbcTemplate.queryForObject(sql, new Object[]{id}, productRowMapper);
            return Optional.ofNullable(product);
        } catch (EmptyResultDataAccessException e) { // แก้ไขให้เจาะจง Exception มากขึ้น
            // นี่คือ Exception ที่คาดหวังเมื่อ queryForObject ไม่เจอข้อมูล
            return Optional.empty();
        }
    }

    // เพิ่มข้อมูลใหม่
    public int save(Product product) {
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        return jdbcTemplate.update(sql, product.name(), product.price());
    }

    // แก้ไขข้อมูล
    public int update(Integer id, Product product) {
        String sql = "UPDATE products SET name = ?, price = ? WHERE id = ?";
        return jdbcTemplate.update(sql, product.name(), product.price(), id);
    }

    // ลบข้อมูล
    public int deleteById(Integer id) {
        String sql = "DELETE FROM products WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
