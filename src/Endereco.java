public record Endereco(String cep, String logradouro, String bairro, String localidade, String uf) {
    @Override
    public String toString() {
        return "\nCEP: " + cep +
                "\nlogradouro: " + logradouro +
                "\nbairro: " + bairro +
                "\nlocalidade: " + localidade + "/" + uf + "\n";
    }
}
