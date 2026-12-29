import {Component} from '@angular/core';
import {RouterLink,RouterLinkActive,RouterOutlet} from '@angular/router';
import {MatToolbarModule} from '@angular/material/toolbar';
import {MatSidenavModule} from '@angular/material/sidenav';
import {MatButtonModule} from '@angular/material/button';
@Component({selector:'app-header',standalone:true,imports:[MatToolbarModule],template:'<mat-toolbar class="app-toolbar"><span>CampusFlow / Angular workspace</span><span class="spacer"></span><span class="mode">Monolith lab</span></mat-toolbar>'})
export class HeaderComponent {}
@Component({selector:'app-footer',standalone:true,template:'<footer>CampusFlow · Wipro TalentNext · Chetan</footer>'})
export class FooterComponent {}
@Component({selector:'app-root',standalone:true,imports:[RouterLink,RouterLinkActive,RouterOutlet,MatToolbarModule,MatSidenavModule,MatButtonModule,HeaderComponent,FooterComponent],template:`
<mat-sidenav-container class="layout"><mat-sidenav #nav mode="side" opened class="side"><div class="brand"><span class="brand-mark">CF</span><div><b>CampusFlow</b><small>Academic management</small></div></div><span class="nav-label">WORKSPACE</span><a routerLink="/home" routerLinkActive="active">Overview</a><a routerLink="/students" routerLinkActive="active">Students</a><a routerLink="/add-student" routerLinkActive="active">Register student</a><a routerLink="/labs" routerLinkActive="active">Angular playground</a></mat-sidenav><mat-sidenav-content><app-header/><button mat-button class="menu" (click)="nav.toggle()">Toggle navigation</button><main><router-outlet/></main><app-footer/></mat-sidenav-content></mat-sidenav-container>
`})
export class AppComponent {}
