public class Cliente {

        protected String nome;
        protected int cpf;
        protected String endereco;
        protected int idade;
        protected int telefone;
    
        public Cliente(String nome, int cpf, String endereco, int idade, int telefone) {
            this.nome = nome;
            this.cpf = cpf;
            this.endereco = endereco;
            this.idade = idade;
            this.telefone = telefone;
        };

        public String getNome(){
            return nome;
        }

        public void setNome(String nome){
            this.nome = nome;
        }

        public int getCpf(){
            return cpf;
        }

        public void setCpf(int cpf){
            this.cpf = cpf;
        }

        public String getEndereco(){
            return endereco;
        }

        public void setEndereco(String endereco){
            this.endereco = endereco;
        }

        public int getIdade(){
            return idade;
        }

        public void setIdade(int idade){
            this.idade = idade;
        }

        public int getTelefone(){
            return telefone;
        }

        public void setTelefone(int telefone){
            this.telefone = telefone;
        }

        public static void main(String[] args) {
            Cliente cliente1 = new Cliente("João", 01234, "Rua Alazão", 12, 118674956);
            Cliente cliente2 = new Cliente("Carlos", 26575, "Av. Atônio", 86, 21546378);
            Cliente cliente3 = new Cliente("Marla", 657392, "Bairro Ouro Negro", 34, 51856237);
            Cliente cliente4 = new Cliente("Amanda", 857632947, "Rua Getulio", 26, 5194667);

            String nome_cliente2 = cliente2.getNome();
            int idade_cliente2 = cliente2.getIdade();

            System.out.println(nome_cliente2 + " " + idade_cliente2);

            int cpf_cliente4 = cliente4.getCpf();
            String endereco_cliente4 = cliente4.getEndereco();

            System.out.println(cpf_cliente4 + " " + endereco_cliente4);


        }
    
}
