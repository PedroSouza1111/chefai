package br.com.fiap.chefai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.chefai.model.Receita;

@Service
public class AiService {

    private final ChatClient chatClient;

    @Autowired
    public AiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String gerarSugestao(Receita receita, String tipoSugestao) {

        String promptString = """
                Você é um assistente culinário especialista.
                Analise a receita abaixo e me dê uma sugestão de {sugestao}.

                Seja direto (vá direto para a sugestão) e criativo.

                Receita: {titulo}
                Modo de Preparo: {preparo}
                """;

        PromptTemplate promptTemplate = new PromptTemplate(promptString);
        promptTemplate.add("sugestao", tipoSugestao);
        promptTemplate.add("titulo", receita.getTitulo());
        promptTemplate.add("preparo", receita.getModoDePreparo());

        return chatClient.prompt(promptTemplate.create())
                .call()
                .content();
    }
}
