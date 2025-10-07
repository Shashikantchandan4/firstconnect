package com.firstconnect.ems.web;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.service.InviteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/admin/invites")
public class InvitePageController {

    private final InviteService inviteService;

    public InvitePageController(InviteService inviteService) {
        this.inviteService = inviteService;
    }

    // Load all invites
    @GetMapping
    public String listInvites(Model model) {
        model.addAttribute("invites", inviteService.listInvites());
        return "fragments/invite-rows :: rows";
    }

    // Filter by status (PENDING, SENT)
    @GetMapping("/status/{status}")
    public String listByStatus(@PathVariable String status, Model model) {
        model.addAttribute("invites", inviteService.getInvitesByStatus(status));
        return "fragments/invite-rows :: rows";
    }

    // Load invite details by tempCode
    @GetMapping("/{tempCode}")
    public String inviteDetails(@PathVariable String tempCode, Model model) {
        return inviteService.getByTempCode(tempCode)
                .map(inv -> {
                    model.addAttribute("invite", inv);
                    return "fragments/invite-details :: details";
                })
                .orElse("fragments/invite-details :: notfound");
    }
    @PostMapping("/send")
    public String resendInvite(@RequestParam String tempCode, Model model) {
        inviteService.getByTempCode(tempCode).ifPresent(invite -> {
            // update status to SENT
            invite.setStatus(InviteStatus.SENT);
            inviteService.save(invite);

            // TODO: trigger notification service (email/SMS) here
        });
        model.addAttribute("invite", inviteService.getByTempCode(tempCode).orElse(null));
        return "fragments/invite-details :: details";
    }

    @PostMapping("/cancel")
    public String cancelInvite(@RequestParam String tempCode, Model model) {
        inviteService.getByTempCode(tempCode).ifPresent(invite -> {
            invite.setStatus(InviteStatus.REJECTED);
            inviteService.save(invite);
        });
        model.addAttribute("invite", inviteService.getByTempCode(tempCode).orElse(null));
        return "fragments/invite-details :: details";
    }

}
