package com.documind.common;

import java.util.List;

/** Keep the seed names and training labels together so a prediction always names a real bucket. */
public record DepartmentCatalog(String code, String name, String mailbox, String invite, List<Lesson> lessons) {
    /** Each configured bucket has example words. General is reserved for uncertain results. */
    public record Lesson(String category, String words) {}

    public static final List<DepartmentCatalog> ALL = List.of(
            new DepartmentCatalog("OPERATIONS", "Operations", "operations@company.example", "OPS-2026", List.of(
                    new Lesson("Sub-contractor Production Reports",
                            "production subcontractor output factory manufactured units shift contractor"),
                    new Lesson("Third-Party Quality Test Reports",
                            "quality inspection laboratory testing test tolerance third party"),
                    new Lesson("Delivery Notes & Bills of Lading",
                            "delivery notes lading shipment cargo consignment freight bills"),
                    new Lesson("Equipment Maintenance Quotations",
                            "equipment maintenance quotation servicing repair machinery spare parts"))),
            new DepartmentCatalog("FINANCE", "Finance", "finance@company.example", "FIN-2026", List.of(
                    new Lesson("Supplier Invoices",
                            "supplier invoice invoices subtotal payable vat total amount"),
                    new Lesson("Utility Bills",
                            "utility bills electricity water meter consumption tariff energy"),
                    new Lesson("Payment Receipts",
                            "payment receipts receipt paid received transaction settlement confirmation"),
                    new Lesson("Credit / Debit Notes",
                            "credit debit notes note adjustment reversal balance memo"))),
            new DepartmentCatalog("HR", "Human Resources", "hr@company.example", "HR-2026", List.of(
                    new Lesson("Job Applications / CVS (ATS Module)",
                            "job applications cvs ats resume candidate curriculum vitae"),
                    new Lesson("Educational & Skill Certificates",
                            "educational skill certificates degree diploma certificate qualification university"),
                    new Lesson("External Training Proposals",
                            "external training proposals course workshop seminar proposal learning"))),
            new DepartmentCatalog("PROCUREMENT", "Procurement", "procurement@company.example", "PROC-2026", List.of(
                    new Lesson("Supplier Quotations",
                            "supplier quotations quotation quote pricing estimate bid rfq"),
                    new Lesson("Proforma Invoices",
                            "proforma invoices invoice provisional advance payment validity preliminary"),
                    new Lesson("Supplier Registration Forms",
                            "supplier registration forms onboarding vendor register company details"),
                    new Lesson("Delivery Schedules",
                            "delivery schedules schedule dates dispatch shipment timeline batches"))),
            new DepartmentCatalog("LEGAL", "Legal", "legal@company.example", "LEG-2026", List.of(
                    new Lesson("Commercial Contracts",
                            "commercial contracts contract agreement clause parties liability signature"),
                    new Lesson("Legal Notices",
                            "legal notices notice demand litigation court dispute attorney"),
                    new Lesson("Regulatory / Export Compliance Certificates",
                            "regulatory export compliance certificates customs regulations permit certification"))),
            new DepartmentCatalog("CUSTOMER_SERVICE", "Customer Service", "support@company.example", "SUP-2026", List.of(
                    new Lesson("Customer Complaints",
                            "customer complaints complaint dissatisfaction issue feedback damaged service"),
                    new Lesson("Refund / Return Requests",
                            "refund return requests reimbursement money exchange returned refunding"),
                    new Lesson("Warranty Claims",
                            "warranty claims guarantee claim defect serial replacement coverage"),
                    new Lesson("Order Modification Requests",
                            "order modification requests change amend update quantity address"))));
}
