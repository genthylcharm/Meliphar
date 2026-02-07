package com.meliphar.QuanLyKho.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meliphar.QuanLyKho.entity.AuditTrail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;

public class BaseAuditListener {
    private static final ObjectMapper mapper = new ObjectMapper();

    @PostPersist
    public void afterInsert(Object entity) {
        audit("INSERT", null, entity);
    }

    @PostUpdate
    public void afterUpdate(Object entity) {
        audit("UPDATE", null, entity);
    }

    @PostRemove
    public void afterDelete(Object entity) {
        audit("DELETE", entity, null);
    }

    private void audit(String action, Object oldValue, Object newValue) {
        try {
            AuditTrail log = new AuditTrail();
            log.setTableName(entityName(newValue != null ? newValue : oldValue));
            log.setRecordId(entityId(newValue != null ? newValue : oldValue));
            log.setAction(action);
            log.setOldValue(oldValue == null ? null : mapper.writeValueAsString(oldValue));
            log.setNewValue(newValue == null ? null : mapper.writeValueAsString(newValue));
            log.setChangedBy(AuditContext.getUserId());

            EntityManager em = EntityManagerProvider.get();
            em.persist(log);
        } catch (Exception ignored) {}
    }

    private String entityName(Object entity) {
        return entity.getClass().getSimpleName();
    }

    private Long entityId(Object entity) {
        try {
            var f = entity.getClass().getDeclaredField("id");
            f.setAccessible(true);
            return (Long) f.get(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
