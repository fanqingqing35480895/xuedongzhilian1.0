package com.xuedongzhilian.controller;


import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.service.IFollowService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 好友关注
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
@RestController
@RequestMapping("/follow")
public class FollowController {
    @Resource
    private IFollowService followService;
    //关注

    /**
     * 关注和取关
     * @param followUserId 被关注的id
     * @param isFollow  是否关注
     * @return
     */
    @PutMapping("/{id}/{isFollow}")
    public Result follow(@PathVariable("id") Long followUserId, @PathVariable("isFollow") Boolean isFollow) {
        return followService.follow(followUserId, isFollow);
    }
    //取消关注

    /**
     * 查询是否关注
     * @param followUserId 被关注的id
     * @return
     */
    @GetMapping("/or/not/{id}")
    public Result isFollow(@PathVariable("id") Long followUserId) {
        return followService.isFollow(followUserId);
    }
    //查看共同关注,取两个用户id关注的交集
    @GetMapping("/common/{id}")
    public Result followCommons(@PathVariable("id") Long id) {
        return followService.followCommons(id);
    }
}
