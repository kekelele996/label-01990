package com.admin.mapper;

import com.admin.dto.UserRoleMapping;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserRoleMapper {
    
    int insert(@Param("userId") Long userId, @Param("roleId") Long roleId);
    
    int batchInsert(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);
    
    int deleteByUserId(@Param("userId") Long userId);
    
    int deleteByRoleId(@Param("roleId") Long roleId);
    
    List<Long> selectRoleIdsByUserId(@Param("userId") Long userId);
    
    int countByRoleId(@Param("roleId") Long roleId);
    
    List<UserRoleMapping> selectUserRoleMappingsByUserIds(@Param("userIds") List<Long> userIds);
}
