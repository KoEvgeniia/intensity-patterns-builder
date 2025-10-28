package ru.liga.intensitypatterns.model;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class Application {

    private final String name;
    private final Client client;
    private BigDecimal creditAmount;
    private Integer creditTerm;
    private String product;
    private ApplicationStatus status;
    private String approvedBy;
    private String creditPurpose;
    private Double rate;
    private Double eir;

    public Application(Builder builder) {
        this.name = builder.name;
        this.client = builder.client;
        this.creditAmount = builder.creditAmount;
        this.creditTerm = builder.creditTerm;
        this.product = builder.product;
        this.status = builder.status;
        this.approvedBy = builder.approvedBy;
        this.creditPurpose = builder.creditPurpose;
        this.rate = builder.rate;
        this.eir = builder.eir;
    }

    public static class Builder {
        private final String name;
        private final Client client;
        private final BigDecimal creditAmount;
        private final Integer creditTerm;
        private String product;
        private ApplicationStatus status;
        private String approvedBy;
        private String creditPurpose;
        private Double rate;
        private Double eir;

        public Builder(String name, Client client, BigDecimal creditAmount, Integer creditTerm) {
            this.name = name;
            this.client = client;
            this.creditAmount = creditAmount;
            this.creditTerm = creditTerm;
        }

        public Builder setProduct(String product) {
            this.product = product;
            return this;
        }

        public Builder setStatus(ApplicationStatus status) {
            this.status = status;
            return this;
        }

        public Builder setApprovedBy(String approvedBy) {
            this.approvedBy = approvedBy;
            return this;
        }

        public Builder setCreditPurpose(String creditPurpose) {
            this.creditPurpose = creditPurpose;
            return this;
        }

        public Builder setRate(Double rate) {
            this.rate = rate;
            return this;
        }

        public Builder setEir(Double eir) {
            this.eir = eir;
            return this;
        }

        public Application build() {
            return new Application(this);
        }
    }

    @Override
    public String toString() {
        return "Application{" +
                "name='" + name + '\'' +
                ", client=" + client.fio() +
                ", creditAmount=" + creditAmount +
                ", creditTerm=" + creditTerm +
                ", product='" + product + '\'' +
                ", status=" + status +
                ", approvedBy='" + approvedBy + '\'' +
                ", creditPurpose='" + creditPurpose + '\'' +
                ", rate=" + rate +
                ", eir=" + eir +
                '}';
    }
}