package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.emums.DefaultEnum;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.repository.AddressRepository;
import com.hanma.jingdong0313.service.AddressService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository repository;
//服务端
    @Override
    public List<Address> findAll() {

        List<Address> addresses= repository.findAll();

        return addresses;
    }
    @Override
    public Page<Address> findAll(Integer page,Integer size) {

        Page<Address> addressPage= repository.findAll(PageRequest.of(page-1,size));

        return addressPage;
    }

    @Override
    public void deleteById(Integer id) {
        if(id==null){
            log.error("id不存在！");
            return;
        }
        repository.deleteById(id);
    }
    @Override
    public List<Address> findByLikeName(String name) {
        List<Address> addressList = repository.findByRealNameContaining(name);
        return addressList;
    }

    @Override
    public Address findById(Integer id) {
        Address address = repository.findById(id).orElse(null);

        return address;
    }

    @Override
    public void save(Address address) {
        repository.save(address);

    }
    //用户端
    @Override
    public Address add(Integer userId, Address address) {
        //这里后期验证用户的真实性，是否是当前用户
        address.setUserId(userId);
        return repository.save(address);
    }

    @Override
    @Transactional
    public Address saveAddress(Integer userId, Address address) {
        //验证地址是否存在
        Address result = repository.getById(address.getId());
        if(result == null){
            throw new SellException(ResultEnum.ADDRESS_EXISIT);
        }
        //验证用户是否一致
        if(result.getUserId() != userId){
            throw new SellException(ResultEnum.ADDRESS_USER_ERROR);
        }
        //这里需要做出处理的，有两种情况一种是修改信息，一种是设置默认地址
        log.info("更新默认地址default={}",address);
        if(address.getIsDefault() == 1){//设置默认地址为普通地址
            //把曾经是默认地址的修改成不是默认地址的
            Address exists = repository.findByUserIdAndIsDefault(userId, DefaultEnum.DEFAULT_YES.getCode());
            if(exists != null){//修改成非默认地址
                exists.setIsDefault(DefaultEnum.DEFAULT_NO.getCode());
                repository.save(exists);
            }
            //修改成默认地址
            result.setIsDefault(DefaultEnum.DEFAULT_YES.getCode());
            log.info("更新默认地址result={}",result);
            return repository.save(result);
        }else{
            address.setIsDefault(result.getIsDefault());
            log.info("更新地址信息result={}",address);
            return repository.save(address);
        }
    }

    @Override
    public Address getDefault(Integer userId) {
        Address address = repository.findByUserIdAndIsDefault(userId, DefaultEnum.DEFAULT_YES.getCode());
        return address;
    }

    @Override
    public List<Address> findAll(Integer userId) {
        return repository.findAllByUserId(userId);
    }
}
