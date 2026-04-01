package com.admin.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface RolePermissionMapper {
    
    int insert(@Param("roleId") Long roleId, @Param("permissionId") Long permissionId);
    
    int batchInsert(@Param("roleId") Long roleId, @Param("permissionIds") List<Long> permissionIds);
    
    int deleteByRoleId(@Param("roleId") Long roleId);
    
    int deleteByPermissionId(@Param("permissionId") Long permissionId);
    
    List<Long> selectPermissionIdsByRoleId(@Param("roleId") Long roleId);
    
    List<Map<String, Object>> selectPermissionIdsByRoleIds(@Param("roleIds") List<Long> roleIds);
    
    int countByPermissionId(@Param("permissionId") Long permissionId);
}
