package Tamagotchi;

abstract class Animal {
    protected String tipo;
    protected int energia;
    protected int saude;
    protected int felicidade;
    protected int higiene;

    public Animal(String tipo) {
        this.tipo = tipo;
        this.energia = 100;
        this.saude = 100;
        this.felicidade = 100;
        this.higiene = 100;
    }

    public void brincar() {
        felicidade += 15;
        energia -= 10;
        higiene -= 5;
        validarLimites();
        validarEstado();
        System.out.println(tipo + " brincou e está mais feliz!");
    }

    public void dormir() {
        energia += 30;
        higiene -= 5;
        validarLimites();
        validarEstado();
        System.out.println(tipo + " descansou e recuperou energia!");
    }

    public void comer() {
        energia += 10;
        saude += 10;
        higiene -= 10;
        validarLimites();
        validarEstado();
        System.out.println(tipo + " comeu e se sente melhor!");
    }

    public void cuidarHigiene() {
        higiene = 100;
        energia -= 5;
        validarLimites();
        validarEstado();
        System.out.println(tipo + " tomou banho e está limpinho!");
    }

    public void cuidarSaude() {
        saude += 20;
        energia -= 10;
        felicidade -= 5;
        validarLimites();
        validarEstado();
        System.out.println(tipo + " foi ao veterinário e está mais saudável!");
    }

    public void validarEstado() {
        if (felicidade <= 0) {
            saude -= 20;
            System.out.println("⚠️ Seu " + tipo + " está triste! Saúde -20!");
        }
        if (energia <= 0) {
            saude -= 10;
            System.out.println("⚠️ Seu " + tipo + " está exausto! Saúde -10!");
        }
        if (higiene <= 0) {
            saude -= 15;
            System.out.println("⚠️ Seu " + tipo + " está sujo! Saúde -15!");
        }

        if (saude <= 0) {
            morrer();
        }
    }

    public void validarLimites() {
        energia = Math.max(0, Math.min(100, energia));
        saude = Math.max(0, Math.min(100, saude));
        felicidade = Math.max(0, Math.min(100, felicidade));
        higiene = Math.max(0, Math.min(100, higiene));
    }

    public void morrer() {
        System.out.println("💀 Seu " + tipo + " morreu... 😢");
        System.exit(0);
    }

    public void exibirStatus() {
        System.out.println("\n----- STATUS DO " + tipo.toUpperCase() + " -----");
        System.out.println("Energia: " + energia);
        System.out.println("Saúde: " + saude);
        System.out.println("Felicidade: " + felicidade);
        System.out.println("Higiene: " + higiene);
        System.out.println("-----------------------------------\n");
    }
}
