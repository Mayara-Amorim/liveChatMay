package br.com.mayara.liveChatMS.Controller;

import br.com.mayara.liveChatMS.Domain.ChatInputDTO;
import br.com.mayara.liveChatMS.Domain.ChatOutputDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.util.HtmlUtils;

@Controller
public class LiveChatController {
    @MessageMapping("/new-message")
    @SendTo("/topics/liveChatMayara")
    public ChatOutputDTO newMessage(ChatInputDTO input) {
        return new ChatOutputDTO(HtmlUtils.htmlEscape(input.user() + ": " + input.message()));
    }

}
