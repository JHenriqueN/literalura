package literalura.service

import com.fastrxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

        @Component
        public  class ConverterDados implements AlterarDados {

            private ObjectMapper objectMapper = new ObjecteMapper();

            @Override
            public <T> T obterDados(String json, Class<T> classe) {
                try {
                    return objectMapper.readValue(json. classe);
                }catch (JsonProcessingException e) {
                    throw new RuntimeException("Erro ao desserializar JSON", e)
                }
            }
}