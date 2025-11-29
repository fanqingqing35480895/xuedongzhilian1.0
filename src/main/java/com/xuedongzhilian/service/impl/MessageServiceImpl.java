package com.xuedongzhilian.service.impl;

import com.xuedongzhilian.entity.Message;
import com.xuedongzhilian.mapper.MessageMapper;
import com.xuedongzhilian.service.IMessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 消息推送服务实现类
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements IMessageService {

}