package btvn.it210_ss13_ex5.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public PrescriptionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription ORDER BY id DESC", Prescription.class)
                .getResultList();
    }

    // Tìm kiếm theo mã bệnh nhân
    public List<Prescription> findByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription p WHERE p.patientCode = :code", Prescription.class)
                .setParameter("code", code)
                .getResultList();
    }

    // Lưu đơn thuốc mới (Cascade.ALL sẽ lo phần chi tiết)
    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().saveOrUpdate(prescription);
    }

    // Hàm lấy đơn thuốc kèm chi tiết (Khắc phục LazyInitializationException)
    public Prescription findByIdWithDetails(Long id) {
        return sessionFactory.getCurrentSession()
                .createQuery("SELECT p FROM Prescription p JOIN FETCH p.details WHERE p.id = :id", Prescription.class)
                .setParameter("id", id)
                .uniqueResult();
    }
}
