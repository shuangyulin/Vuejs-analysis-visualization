package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 景点数据
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-09-20 17:32:12
 */
@TableName("jingdianshuju")
public class JingdianshujuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JingdianshujuEntity() {
		
	}
	
	public JingdianshujuEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 景点名称
	 */
					
	private String jingdianmingcheng;
	
	/**
	 * 等级
	 */
					
	private String dengji;
	
	/**
	 * 所属省份
	 */
					
	private String suoshushengfen;
	
	/**
	 * 景点数量
	 */
					
	private Integer jingdianshuliang;
	
	/**
	 * 所属城市
	 */
					
	private String suoshuchengshi;
	
	/**
	 * 所属区县
	 */
					
	private String suoshuquxian;
	
	/**
	 * 地址
	 */
					
	private String dizhi;
	
	/**
	 * 当前等级评定时间
	 */
					
	private String dangqiandengjipingdingshijian;
	
	/**
	 * 相关文件发布时间
	 */
					
	private String xiangguanwenjianfabushijian;
	
	/**
	 * 坐标(GCJ02)Lng
	 */
					
	private String zuobiao;
	
	/**
	 * 坐标(GCJ02)Lat
	 */
					
	private String zuobiao1;
	
	/**
	 * 坐标(BD09)Lng
	 */
					
	private String zuobiao2;
	
	/**
	 * 坐标(BD09)Lat
	 */
					
	private String zuobiao3;
	
	/**
	 * 坐标(WGS84)Lng
	 */
					
	private String zuobiao4;
	
	/**
	 * 坐标(WGS84)Lat
	 */
					
	private String zuobiao5;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：景点名称
	 */
	public void setJingdianmingcheng(String jingdianmingcheng) {
		this.jingdianmingcheng = jingdianmingcheng;
	}
	/**
	 * 获取：景点名称
	 */
	public String getJingdianmingcheng() {
		return jingdianmingcheng;
	}
	/**
	 * 设置：等级
	 */
	public void setDengji(String dengji) {
		this.dengji = dengji;
	}
	/**
	 * 获取：等级
	 */
	public String getDengji() {
		return dengji;
	}
	/**
	 * 设置：所属省份
	 */
	public void setSuoshushengfen(String suoshushengfen) {
		this.suoshushengfen = suoshushengfen;
	}
	/**
	 * 获取：所属省份
	 */
	public String getSuoshushengfen() {
		return suoshushengfen;
	}
	/**
	 * 设置：景点数量
	 */
	public void setJingdianshuliang(Integer jingdianshuliang) {
		this.jingdianshuliang = jingdianshuliang;
	}
	/**
	 * 获取：景点数量
	 */
	public Integer getJingdianshuliang() {
		return jingdianshuliang;
	}
	/**
	 * 设置：所属城市
	 */
	public void setSuoshuchengshi(String suoshuchengshi) {
		this.suoshuchengshi = suoshuchengshi;
	}
	/**
	 * 获取：所属城市
	 */
	public String getSuoshuchengshi() {
		return suoshuchengshi;
	}
	/**
	 * 设置：所属区县
	 */
	public void setSuoshuquxian(String suoshuquxian) {
		this.suoshuquxian = suoshuquxian;
	}
	/**
	 * 获取：所属区县
	 */
	public String getSuoshuquxian() {
		return suoshuquxian;
	}
	/**
	 * 设置：地址
	 */
	public void setDizhi(String dizhi) {
		this.dizhi = dizhi;
	}
	/**
	 * 获取：地址
	 */
	public String getDizhi() {
		return dizhi;
	}
	/**
	 * 设置：当前等级评定时间
	 */
	public void setDangqiandengjipingdingshijian(String dangqiandengjipingdingshijian) {
		this.dangqiandengjipingdingshijian = dangqiandengjipingdingshijian;
	}
	/**
	 * 获取：当前等级评定时间
	 */
	public String getDangqiandengjipingdingshijian() {
		return dangqiandengjipingdingshijian;
	}
	/**
	 * 设置：相关文件发布时间
	 */
	public void setXiangguanwenjianfabushijian(String xiangguanwenjianfabushijian) {
		this.xiangguanwenjianfabushijian = xiangguanwenjianfabushijian;
	}
	/**
	 * 获取：相关文件发布时间
	 */
	public String getXiangguanwenjianfabushijian() {
		return xiangguanwenjianfabushijian;
	}
	/**
	 * 设置：坐标(GCJ02)Lng
	 */
	public void setZuobiao(String zuobiao) {
		this.zuobiao = zuobiao;
	}
	/**
	 * 获取：坐标(GCJ02)Lng
	 */
	public String getZuobiao() {
		return zuobiao;
	}
	/**
	 * 设置：坐标(GCJ02)Lat
	 */
	public void setZuobiao1(String zuobiao1) {
		this.zuobiao1 = zuobiao1;
	}
	/**
	 * 获取：坐标(GCJ02)Lat
	 */
	public String getZuobiao1() {
		return zuobiao1;
	}
	/**
	 * 设置：坐标(BD09)Lng
	 */
	public void setZuobiao2(String zuobiao2) {
		this.zuobiao2 = zuobiao2;
	}
	/**
	 * 获取：坐标(BD09)Lng
	 */
	public String getZuobiao2() {
		return zuobiao2;
	}
	/**
	 * 设置：坐标(BD09)Lat
	 */
	public void setZuobiao3(String zuobiao3) {
		this.zuobiao3 = zuobiao3;
	}
	/**
	 * 获取：坐标(BD09)Lat
	 */
	public String getZuobiao3() {
		return zuobiao3;
	}
	/**
	 * 设置：坐标(WGS84)Lng
	 */
	public void setZuobiao4(String zuobiao4) {
		this.zuobiao4 = zuobiao4;
	}
	/**
	 * 获取：坐标(WGS84)Lng
	 */
	public String getZuobiao4() {
		return zuobiao4;
	}
	/**
	 * 设置：坐标(WGS84)Lat
	 */
	public void setZuobiao5(String zuobiao5) {
		this.zuobiao5 = zuobiao5;
	}
	/**
	 * 获取：坐标(WGS84)Lat
	 */
	public String getZuobiao5() {
		return zuobiao5;
	}

}
