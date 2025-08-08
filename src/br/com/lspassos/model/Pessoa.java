package br.com.lspassos.model;

        public class Pessoa {
            String nome;
            String genero;

        public Pessoa(String nome, String genero) {
            this.nome= nome;
            this.genero = genero;
        }

        public String getNome() {
            return nome;
        }
        public String getGenero() {
            return genero;
        }
}
