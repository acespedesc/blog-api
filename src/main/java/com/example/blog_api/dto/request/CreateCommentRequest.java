    package com.example.blog_api.dto.request;
    import jakarta.validation.constraints.Email;
    import jakarta.validation.constraints.Max;
    import jakarta.validation.constraints.Min;
    import jakarta.validation.constraints.NotBlank;
    import lombok.Data;

    @Data
    public class CreateCommentRequest {

       /* @NotBlank(message = "El ID del blog es obligatorio")
        private String blogId;*/

        @NotBlank(message = "Nombre es obligatorio")
        private String nombre;

        @Email(message = "Correo inválido")
        private String correo;

        @NotBlank(message = "País es obligatorio")
        private String pais;

        @NotBlank(message = "Contenido es obligatorio")
        private String contenido;

        @Min(value = 0, message = "Puntuación mínima 0")
        @Max(value = 10, message = "Puntuación máxima 10")
        private int puntuacion;
    }
