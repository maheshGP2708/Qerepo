//describe the test suite
describe('My First Test', () => {
    //it defines title 
    beforeEach(()=>{
        cy.visit('http://localhost:3000/')
    })
    it('visits the page', () => {
        //to open the page
       
        //toverify the correct page 
        cy.contains("Todo List")
    })


    it('check the input', () => {
    //click on the  to-do input
    cy.get('[data-cy="todo-input"]').type('search')
    //click the butoom
    cy.get('[data-cy="add-button"]').click();
    //verify the elemt present
    cy.get('[data-cy="todo-text"]').should('contain','search')
    cy.get('[data-cy="todo-input"]').type('speed{enter}')
    cy.get('[data-cy="todo-input"]').type('slow typing', { delay: 200 })
    cy.get('[data-cy="add-button"]').click();
    //delete
    cy.get(':nth-child(3) > [data-cy="delete-button"]').click();
    //visible
     cy.get(':nth-child(1) > [data-cy="todo-text"]').should('be.visible')
    cy.get(':nth-child(2) > [data-cy="todo-text"]').should('be.visible')

    //verify
     cy.get(':nth-child(1) > [data-cy="todo-checkbox"]').check()
    cy.get(':nth-child(2) > [data-cy="todo-checkbox"]').check()
    cy.get('[data-cy="todo-count"]').contains('Completed: 2').should('be.visible')
  })


})